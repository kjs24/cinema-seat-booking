package com.example.cinema.dao;

import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.BookingSummary;
import com.example.cinema.model.Movie;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class MockBookingDao implements BookingDao {
    private final List<MockBooking> bookings = new ArrayList<>();
    private final MockMovieDao movieDao;
    private final MockSeatDao seatDao;
    private int nextId = 1;

    public MockBookingDao(MockMovieDao movieDao, MockSeatDao seatDao) {
        this.movieDao = movieDao;
        this.seatDao = seatDao;
    }

    @Override
    public void create(int userId, BookingRequest request, int[] seatIds) {
        Movie movie = movieDao.findById(request.getMovieId());
        int totalPrice = request.getChildCount() * movie.getChildPrice()
                + request.getTeenCount() * movie.getTeenPrice()
                + request.getAdultCount() * movie.getAdultPrice();
        bookings.add(new MockBooking(nextId++, userId, request, seatIds, totalPrice, LocalDateTime.now().toString()));
        seatDao.markReserved(request.getMovieId(), seatIds);
    }

    @Override
    public List<BookingSummary> findByUserId(int userId) {
        List<BookingSummary> result = new ArrayList<>();
        for (MockBooking booking : bookings) {
            if (booking.userId == userId) {
                Movie movie = movieDao.findById(booking.request.getMovieId());
                result.add(new BookingSummary(booking.id, movie.getTitle(), movie.getShowTime(),
                        booking.request.getChildCount(), booking.request.getTeenCount(), booking.request.getAdultCount(),
                        booking.totalPrice, joinSeats(booking.seatIds), booking.createdAt));
            }
        }
        return result;
    }

    @Override
    public void cancel(int bookingId, int userId) {
        Iterator<MockBooking> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            MockBooking booking = iterator.next();
            if (booking.id == bookingId && booking.userId == userId) {
                seatDao.markCanceled(booking.request.getMovieId(), booking.seatIds);
                iterator.remove();
                return;
            }
        }
    }

    private String joinSeats(int[] seatIds) {
        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < seatIds.length; i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append("Seat#").append(seatIds[i]);
        }
        return builder.toString();
    }

    private static class MockBooking {
        private final int id;
        private final int userId;
        private final BookingRequest request;
        private final int[] seatIds;
        private final int totalPrice;
        private final String createdAt;

        private MockBooking(int id, int userId, BookingRequest request, int[] seatIds, int totalPrice, String createdAt) {
            this.id = id;
            this.userId = userId;
            this.request = request;
            this.seatIds = seatIds;
            this.totalPrice = totalPrice;
            this.createdAt = createdAt;
        }
    }
}
