package com.example.cinema.dao;

import com.example.cinema.model.Seat;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcSeatDao implements SeatDao {
    private final String url = getEnv("DB_URL", "jdbc:mysql://db:3306/cinema?useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci&serverTimezone=Asia/Seoul");
    private final String username = getEnv("DB_USER", "cinema_user");
    private final String password = getEnv("DB_PASSWORD", "cinema_password");

    @Override
    public List<Seat> findByMovieId(int movieId, int userId) {
        List<Seat> seats = new ArrayList<>();
        String sql = "SELECT s.id, s.seat_code, s.row_name, s.seat_number, " +
                "CASE WHEN r.seat_id IS NULL THEN 0 ELSE 1 END AS reserved, " +
                "CASE WHEN r.user_id = ? THEN 1 ELSE 0 END AS mine " +
                "FROM seats s LEFT JOIN (" +
                "  SELECT bs.seat_id, b.user_id FROM booking_seats bs " +
                "  JOIN bookings b ON bs.booking_id = b.id " +
                "  WHERE b.movie_id = ? AND b.status = 'ACTIVE'" +
                ") r ON s.id = r.seat_id " +
                "ORDER BY s.id";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, movieId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    seats.add(new Seat(rs.getInt("id"), rs.getString("seat_code"), rs.getString("row_name"),
                            rs.getInt("seat_number"), rs.getInt("reserved") == 1, rs.getInt("mine") == 1));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to select seats", e);
        }
        return seats;
    }

    private String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
