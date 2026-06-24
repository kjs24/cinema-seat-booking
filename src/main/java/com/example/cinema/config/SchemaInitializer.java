package com.example.cinema.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;

@WebListener
public class SchemaInitializer implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {
        if (!"true".equalsIgnoreCase(System.getenv().getOrDefault("INIT_DB", "false"))) {
            return;
        }

        String url = System.getenv("DB_URL");
        String user = System.getenv("DB_USER");
        String password = System.getenv("DB_PASSWORD");

        if (url == null || user == null || password == null) {
            throw new IllegalStateException("INIT_DB=true requires DB_URL, DB_USER, and DB_PASSWORD");
        }

        try (Connection conn = DriverManager.getConnection(url, user, password);
             Statement stmt = conn.createStatement()) {
            for (String sql : statements()) {
                stmt.execute(sql);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to initialize cloud database schema", e);
        }
    }

    private String[] statements() {
        return new String[]{
                "CREATE TABLE IF NOT EXISTS users (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "username VARCHAR(50) NOT NULL UNIQUE, " +
                        "password VARCHAR(100) NOT NULL, " +
                        "display_name VARCHAR(50) NOT NULL)",

                "CREATE TABLE IF NOT EXISTS movies (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "title VARCHAR(100) NOT NULL, " +
                        "rating VARCHAR(30) NOT NULL, " +
                        "show_time VARCHAR(30) NOT NULL, " +
                        "poster_path VARCHAR(200) NOT NULL, " +
                        "child_price INT NOT NULL, " +
                        "teen_price INT NOT NULL, " +
                        "adult_price INT NOT NULL)",

                "CREATE TABLE IF NOT EXISTS seats (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "seat_code VARCHAR(10) NOT NULL UNIQUE, " +
                        "row_name VARCHAR(5) NOT NULL, " +
                        "seat_number INT NOT NULL)",

                "CREATE TABLE IF NOT EXISTS bookings (" +
                        "id INT PRIMARY KEY AUTO_INCREMENT, " +
                        "user_id INT NOT NULL, " +
                        "movie_id INT NOT NULL, " +
                        "child_count INT NOT NULL, " +
                        "teen_count INT NOT NULL, " +
                        "adult_count INT NOT NULL, " +
                        "total_price INT NOT NULL, " +
                        "status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE', " +
                        "created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP)",

                "CREATE TABLE IF NOT EXISTS booking_seats (" +
                        "booking_id INT NOT NULL, " +
                        "seat_id INT NOT NULL, " +
                        "PRIMARY KEY (booking_id, seat_id))",

                "INSERT INTO users (username, password, display_name) " +
                        "SELECT 'demo', 'demo1234', 'Demo User' " +
                        "WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'demo')",

                "INSERT INTO users (username, password, display_name) " +
                        "SELECT 'guest', 'guest1234', 'Guest User' " +
                        "WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'guest')",

                "INSERT INTO movies (title, rating, show_time, poster_path, child_price, teen_price, adult_price) " +
                        "SELECT '군체', '15세 관람가', '2026-06-22 14:00', 'posters/gunche.jpg', 7000, 9000, 12000 " +
                        "WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = '군체')",

                "INSERT INTO movies (title, rating, show_time, poster_path, child_price, teen_price, adult_price) " +
                        "SELECT '백룸', '15세 관람가', '2026-06-22 17:00', 'posters/backroom.jpg', 7000, 9000, 12000 " +
                        "WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = '백룸')",

                "INSERT INTO movies (title, rating, show_time, poster_path, child_price, teen_price, adult_price) " +
                        "SELECT '포레스트 검프', '12세 관람가', '2026-06-22 20:00', 'posters/forrest-gump.jpg', 6000, 8000, 11000 " +
                        "WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = '포레스트 검프')",

                "INSERT INTO movies (title, rating, show_time, poster_path, child_price, teen_price, adult_price) " +
                        "SELECT '인사이드 아웃', '전체 관람가', '2026-06-22 22:00', 'posters/insideout.jpg', 6000, 8000, 11000 " +
                        "WHERE NOT EXISTS (SELECT 1 FROM movies WHERE title = '인사이드 아웃')",

                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-1', 'A', 1 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-1')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-2', 'A', 2 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-2')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-3', 'A', 3 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-3')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-4', 'A', 4 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-4')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-5', 'A', 5 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-5')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'A-6', 'A', 6 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'A-6')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-1', 'B', 1 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-1')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-2', 'B', 2 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-2')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-3', 'B', 3 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-3')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-4', 'B', 4 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-4')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-5', 'B', 5 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-5')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'B-6', 'B', 6 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'B-6')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-1', 'C', 1 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-1')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-2', 'C', 2 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-2')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-3', 'C', 3 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-3')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-4', 'C', 4 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-4')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-5', 'C', 5 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-5')",
                "INSERT INTO seats (seat_code, row_name, seat_number) " +
                        "SELECT 'C-6', 'C', 6 WHERE NOT EXISTS (SELECT 1 FROM seats WHERE seat_code = 'C-6')"
        };
    }
}
