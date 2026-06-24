package com.example.cinema.dao;

import com.example.cinema.model.Movie;
import java.util.List;

public interface MovieDao {
    List<Movie> findAll();

    Movie findById(int id);
}
