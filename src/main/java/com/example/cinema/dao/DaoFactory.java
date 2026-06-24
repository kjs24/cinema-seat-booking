package com.example.cinema.dao;

public class DaoFactory {
    private static final MockMovieDao MOCK_MOVIE_DAO = new MockMovieDao();
    private static final MockSeatDao MOCK_SEAT_DAO = new MockSeatDao();
    private static final UserDao MOCK_USER_DAO = new MockUserDao();
    private static final BookingDao MOCK_BOOKING_DAO = new MockBookingDao(MOCK_MOVIE_DAO, MOCK_SEAT_DAO);

    public static UserDao userDao() {
        if (isMock()) {
            return MOCK_USER_DAO;
        }
        return new JdbcUserDao();
    }

    public static SeatDao seatDao() {
        if (isMock()) {
            return MOCK_SEAT_DAO;
        }
        return new JdbcSeatDao();
    }

    public static MovieDao movieDao() {
        if (isMock()) {
            return MOCK_MOVIE_DAO;
        }
        return new JdbcMovieDao();
    }

    public static BookingDao bookingDao() {
        if (isMock()) {
            return MOCK_BOOKING_DAO;
        }
        return new JdbcBookingDao();
    }

    private static boolean isMock() {
        return "mock".equalsIgnoreCase(System.getenv().getOrDefault("DAO_MODE", "db"));
    }
}
