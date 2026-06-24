package com.example.cinema.dao;

import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.BookingSummary;
import com.example.cinema.model.Movie;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class JdbcBookingDao implements BookingDao {
    private final String url = getEnv("DB_URL", "jdbc:mysql://db:3306/cinema?useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci&serverTimezone=Asia/Seoul");
    private final String username = getEnv("DB_USER", "cinema_user");
    private final String password = getEnv("DB_PASSWORD", "cinema_password");
    private final MovieDao movieDao = new JdbcMovieDao();

    @Override
    public void create(int userId, BookingRequest request, int[] seatIds) {
        Movie movie = movieDao.findById(request.getMovieId());
        int totalPrice = request.getChildCount() * movie.getChildPrice()
                + request.getTeenCount() * movie.getTeenPrice()
                + request.getAdultCount() * movie.getAdultPrice();

        try (Connection conn = DriverManager.getConnection(url, username, password)) {
            conn.setAutoCommit(false);
            try {
                int bookingId = insertBooking(conn, userId, request, totalPrice);
                insertSeats(conn, request.getMovieId(), bookingId, seatIds);
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to create booking", e);
        }
    }

    @Override
    public List<BookingSummary> findByUserId(int userId) {
        List<BookingSummary> result = new ArrayList<>();
        String sql = "SELECT b.id, m.title, m.show_time, b.child_count, b.teen_count, b.adult_count, " +
                "b.total_price, DATE_FORMAT(b.created_at, '%Y-%m-%d %H:%i:%s') AS created_at, " +
                "GROUP_CONCAT(s.seat_code ORDER BY s.id SEPARATOR ', ') AS seat_codes " +
                "FROM bookings b JOIN movies m ON b.movie_id = m.id " +
                "JOIN booking_seats bs ON b.id = bs.booking_id JOIN seats s ON bs.seat_id = s.id " +
                "WHERE b.user_id = ? AND b.status = 'ACTIVE' " +
                "GROUP BY b.id, m.title, m.show_time, b.child_count, b.teen_count, b.adult_count, b.total_price, b.created_at " +
                "ORDER BY b.id DESC";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, userId);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    result.add(new BookingSummary(rs.getInt("id"), rs.getString("title"), rs.getString("show_time"),
                            rs.getInt("child_count"), rs.getInt("teen_count"), rs.getInt("adult_count"),
                            rs.getInt("total_price"), rs.getString("seat_codes"), rs.getString("created_at")));
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to select bookings", e);
        }
        return result;
    }

    @Override
    public void cancel(int bookingId, int userId) {
        String sql = "UPDATE bookings SET status = 'CANCELED' WHERE id = ? AND user_id = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, bookingId);
            pstmt.setInt(2, userId);
            pstmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to cancel booking", e);
        }
    }

    private int insertBooking(Connection conn, int userId, BookingRequest request, int totalPrice) throws SQLException {
        String sql = "INSERT INTO bookings (user_id, movie_id, child_count, teen_count, adult_count, total_price, status) VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')";
        try (PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setInt(1, userId);
            pstmt.setInt(2, request.getMovieId());
            pstmt.setInt(3, request.getChildCount());
            pstmt.setInt(4, request.getTeenCount());
            pstmt.setInt(5, request.getAdultCount());
            pstmt.setInt(6, totalPrice);
            pstmt.executeUpdate();
            try (ResultSet rs = pstmt.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        throw new SQLException("Booking id was not generated");
    }

    private void insertSeats(Connection conn, int movieId, int bookingId, int[] seatIds) throws SQLException {
        String sql = "INSERT INTO booking_seats (booking_id, seat_id) " +
                "SELECT ?, ? WHERE NOT EXISTS (" +
                "SELECT 1 FROM booking_seats bs JOIN bookings b ON bs.booking_id = b.id " +
                "WHERE b.movie_id = ? AND b.status = 'ACTIVE' AND bs.seat_id = ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            for (int seatId : seatIds) {
                pstmt.setInt(1, bookingId);
                pstmt.setInt(2, seatId);
                pstmt.setInt(3, movieId);
                pstmt.setInt(4, seatId);
                if (pstmt.executeUpdate() != 1) {
                    throw new SQLException("Seat already reserved: " + seatId);
                }
            }
        }
    }

    private String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
