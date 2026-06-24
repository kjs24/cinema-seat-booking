package com.example.cinema.dao;

import com.example.cinema.model.Seat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class MockSeatDao implements SeatDao {
    private final List<Seat> seats = new ArrayList<>();
    private final Map<Integer, Set<Integer>> reservedByMovie = new HashMap<>();

    public MockSeatDao() {
        int id = 1;
        for (String row : new String[]{"A", "B", "C"}) {
            for (int number = 1; number <= 6; number++) {
                seats.add(new Seat(id++, row + "-" + number, row, number, false, false));
            }
        }
        reservedByMovie.put(1, new HashSet<>());
        reservedByMovie.get(1).add(3);
        reservedByMovie.put(2, new HashSet<>());
        reservedByMovie.get(2).add(8);
    }

    @Override
    public List<Seat> findByMovieId(int movieId, int userId) {
        Set<Integer> reserved = reservedByMovie.getOrDefault(movieId, new HashSet<>());
        List<Seat> result = new ArrayList<>();
        for (Seat seat : seats) {
            boolean isReserved = reserved.contains(seat.getId());
            result.add(new Seat(seat.getId(), seat.getSeatCode(), seat.getRowName(),
                    seat.getSeatNumber(), isReserved, false));
        }
        return result;
    }

    public void markReserved(int movieId, int[] seatIds) {
        Set<Integer> reserved = reservedByMovie.computeIfAbsent(movieId, key -> new HashSet<>());
        for (int seatId : seatIds) {
            reserved.add(seatId);
        }
    }

    public void markCanceled(int movieId, int[] seatIds) {
        Set<Integer> reserved = reservedByMovie.computeIfAbsent(movieId, key -> new HashSet<>());
        for (int seatId : seatIds) {
            reserved.remove(seatId);
        }
    }
}
