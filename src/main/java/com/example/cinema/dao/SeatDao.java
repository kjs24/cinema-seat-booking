package com.example.cinema.dao;

import com.example.cinema.model.Seat;
import java.util.List;

public interface SeatDao {
    List<Seat> findByMovieId(int movieId, int userId);
}
