package com.example.cinema.dao;

import com.example.cinema.model.Movie;
import java.util.ArrayList;
import java.util.List;

public class MockMovieDao implements MovieDao {
    private final List<Movie> movies = new ArrayList<>();

    public MockMovieDao() {
        movies.add(new Movie(1, "군체", "15세 관람가", "2026-06-22 14:00", "posters/gunche.jpg", 7000, 9000, 12000));
        movies.add(new Movie(2, "백룸", "15세 관람가", "2026-06-22 17:00", "posters/backroom.jpg", 7000, 9000, 12000));
        movies.add(new Movie(3, "포레스트 검프", "12세 관람가", "2026-06-22 20:00", "posters/forrest-gump.jpg", 6000, 8000, 11000));
        movies.add(new Movie(4, "인사이드 아웃", "전체 관람가", "2026-06-22 22:00", "posters/insideout.jpg", 6000, 8000, 11000));
    }

    @Override
    public List<Movie> findAll() {
        return new ArrayList<>(movies);
    }

    @Override
    public Movie findById(int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        }
        return null;
    }
}
