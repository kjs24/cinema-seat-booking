CREATE DATABASE IF NOT EXISTS cinema
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_unicode_ci;

SET NAMES utf8mb4 COLLATE utf8mb4_unicode_ci;

CREATE USER IF NOT EXISTS 'cinema_user'@'%' IDENTIFIED BY 'cinema_password';
GRANT ALL PRIVILEGES ON cinema.* TO 'cinema_user'@'%';
FLUSH PRIVILEGES;

USE cinema;

CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    display_name VARCHAR(50) NOT NULL
);

CREATE TABLE IF NOT EXISTS movies (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(100) NOT NULL,
    rating VARCHAR(30) NOT NULL,
    show_time VARCHAR(30) NOT NULL,
    poster_path VARCHAR(200) NOT NULL,
    child_price INT NOT NULL,
    teen_price INT NOT NULL,
    adult_price INT NOT NULL
);

CREATE TABLE IF NOT EXISTS seats (
    id INT PRIMARY KEY AUTO_INCREMENT,
    seat_code VARCHAR(10) NOT NULL UNIQUE,
    row_name VARCHAR(5) NOT NULL,
    seat_number INT NOT NULL
);

CREATE TABLE IF NOT EXISTS bookings (
    id INT PRIMARY KEY AUTO_INCREMENT,
    user_id INT NOT NULL,
    movie_id INT NOT NULL,
    child_count INT NOT NULL,
    teen_count INT NOT NULL,
    adult_count INT NOT NULL,
    total_price INT NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_bookings_user FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_bookings_movie FOREIGN KEY (movie_id) REFERENCES movies(id)
);

CREATE TABLE IF NOT EXISTS booking_seats (
    booking_id INT NOT NULL,
    seat_id INT NOT NULL,
    PRIMARY KEY (booking_id, seat_id),
    CONSTRAINT fk_booking_seats_booking FOREIGN KEY (booking_id) REFERENCES bookings(id),
    CONSTRAINT fk_booking_seats_seat FOREIGN KEY (seat_id) REFERENCES seats(id)
);

INSERT INTO users (username, password, display_name)
SELECT 'demo', 'demo1234', 'Demo User'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'demo');

INSERT INTO users (username, password, display_name)
SELECT 'guest', 'guest1234', 'Guest User'
WHERE NOT EXISTS (SELECT 1 FROM users WHERE username = 'guest');

INSERT INTO movies (title, rating, show_time, poster_path, child_price, teen_price, adult_price)
SELECT title, rating, show_time, poster_path, child_price, teen_price, adult_price
FROM (
    SELECT '군체' title, '15세 관람가' rating, '2026-06-22 14:00' show_time, 'posters/gunche.jpg' poster_path, 7000 child_price, 9000 teen_price, 12000 adult_price UNION ALL
    SELECT '백룸', '15세 관람가', '2026-06-22 17:00', 'posters/backroom.jpg', 7000, 9000, 12000 UNION ALL
    SELECT '포레스트 검프', '12세 관람가', '2026-06-22 20:00', 'posters/forrest-gump.jpg', 6000, 8000, 11000 UNION ALL
    SELECT '인사이드 아웃', '전체 관람가', '2026-06-22 22:00', 'posters/insideout.jpg', 6000, 8000, 11000
) seed
WHERE NOT EXISTS (SELECT 1 FROM movies);

INSERT INTO seats (seat_code, row_name, seat_number)
SELECT seat_code, row_name, seat_number
FROM (
    SELECT 'A-1' seat_code, 'A' row_name, 1 seat_number UNION ALL
    SELECT 'A-2', 'A', 2 UNION ALL
    SELECT 'A-3', 'A', 3 UNION ALL
    SELECT 'A-4', 'A', 4 UNION ALL
    SELECT 'A-5', 'A', 5 UNION ALL
    SELECT 'A-6', 'A', 6 UNION ALL
    SELECT 'B-1', 'B', 1 UNION ALL
    SELECT 'B-2', 'B', 2 UNION ALL
    SELECT 'B-3', 'B', 3 UNION ALL
    SELECT 'B-4', 'B', 4 UNION ALL
    SELECT 'B-5', 'B', 5 UNION ALL
    SELECT 'B-6', 'B', 6 UNION ALL
    SELECT 'C-1', 'C', 1 UNION ALL
    SELECT 'C-2', 'C', 2 UNION ALL
    SELECT 'C-3', 'C', 3 UNION ALL
    SELECT 'C-4', 'C', 4 UNION ALL
    SELECT 'C-5', 'C', 5 UNION ALL
    SELECT 'C-6', 'C', 6
) seed
WHERE NOT EXISTS (SELECT 1 FROM seats);

INSERT INTO bookings (user_id, movie_id, child_count, teen_count, adult_count, total_price, status)
SELECT 1, 1, 0, 0, 1, 12000, 'ACTIVE'
WHERE NOT EXISTS (SELECT 1 FROM bookings);

INSERT INTO booking_seats (booking_id, seat_id)
SELECT 1, 3
WHERE EXISTS (SELECT 1 FROM bookings WHERE id = 1)
  AND NOT EXISTS (SELECT 1 FROM booking_seats WHERE booking_id = 1 AND seat_id = 3);
