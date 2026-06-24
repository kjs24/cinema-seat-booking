package com.example.cinema.model;

public class BookingRequest {
    private int movieId;
    private int childCount;
    private int teenCount;
    private int adultCount;

    public BookingRequest(int movieId, int childCount, int teenCount, int adultCount) {
        this.movieId = movieId;
        this.childCount = childCount;
        this.teenCount = teenCount;
        this.adultCount = adultCount;
    }

    public int getMovieId() {
        return movieId;
    }

    public int getChildCount() {
        return childCount;
    }

    public int getTeenCount() {
        return teenCount;
    }

    public int getAdultCount() {
        return adultCount;
    }

    public int getTotalCount() {
        return childCount + teenCount + adultCount;
    }
}
