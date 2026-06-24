package com.example.cinema.dao;

import com.example.cinema.model.BookingRequest;
import com.example.cinema.model.BookingSummary;
import java.util.List;

public interface BookingDao {
    void create(int userId, BookingRequest request, int[] seatIds);

    List<BookingSummary> findByUserId(int userId);

    void cancel(int bookingId, int userId);
}
