package com.example.cinema.service;

import com.example.cinema.dao.SeatDao;
import com.example.cinema.dao.BookingDao;
import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.BookingSummary;
import com.example.cinema.model.Seat;
import java.util.List;

public class BookingService {
    private final SeatDao seatDao;
    private final BookingDao bookingDao;

    public BookingService(SeatDao seatDao, BookingDao bookingDao) {
        this.seatDao = seatDao;
        this.bookingDao = bookingDao;
    }

    public List<Seat> getSeats(int movieId, int userId) {
        return seatDao.findByMovieId(movieId, userId);
    }

    public void createBooking(int userId, BookingRequest request, int[] seatIds) {
        if (request.getTotalCount() <= 0) {
            throw new IllegalArgumentException("At least one ticket is required");
        }
        if (seatIds == null || seatIds.length != request.getTotalCount()) {
            throw new IllegalArgumentException("Seat count must match ticket count");
        }
        bookingDao.create(userId, request, seatIds);
    }

    public List<BookingSummary> getMyBookings(int userId) {
        return bookingDao.findByUserId(userId);
    }

    public void cancelBooking(int bookingId, int userId) {
        bookingDao.cancel(bookingId, userId);
    }
}
