package com.example.cinema.dao;

import com.example.cinema.model.Movie;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class JdbcMovieDao implements MovieDao {
    private final String url = getEnv("DB_URL", "jdbc:mysql://db:3306/cinema?useSSL=false&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8&connectionCollation=utf8mb4_unicode_ci&serverTimezone=Asia/Seoul");
    private final String username = getEnv("DB_USER", "cinema_user");
    private final String password = getEnv("DB_PASSWORD", "cinema_password");

    @Override
    public List<Movie> findAll() {
        List<Movie> movies = new ArrayList<>();
        String sql = "SELECT id, title, rating, show_time, poster_path, child_price, teen_price, adult_price FROM movies ORDER BY id";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                movies.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to select movies", e);
        }
        return movies;
    }

    @Override
    public Movie findById(int id) {
        String sql = "SELECT id, title, rating, show_time, poster_path, child_price, teen_price, adult_price FROM movies WHERE id = ?";
        try (Connection conn = DriverManager.getConnection(url, username, password);
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return map(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to select movie", e);
        }
        return null;
    }

    private Movie map(ResultSet rs) throws SQLException {
        return new Movie(rs.getInt("id"), rs.getString("title"), rs.getString("rating"),
                rs.getString("show_time"), rs.getString("poster_path"),
                rs.getInt("child_price"), rs.getInt("teen_price"), rs.getInt("adult_price"));
    }

    private String getEnv(String key, String defaultValue) {
        String value = System.getenv(key);
        return value == null || value.isBlank() ? defaultValue : value;
    }
}
