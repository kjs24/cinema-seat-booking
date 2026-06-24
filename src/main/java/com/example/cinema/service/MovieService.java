package com.example.cinema.service;

import com.example.cinema.dao.MovieDao;
import com.example.cinema.model.Movie;
import java.util.List;

public class MovieService {
    private final MovieDao movieDao;

    public MovieService(MovieDao movieDao) {
        this.movieDao = movieDao;
    }

    public List<Movie> getMovies() {
        return movieDao.findAll();
    }

    public Movie getMovie(int id) {
        return movieDao.findById(id);
    }
}
