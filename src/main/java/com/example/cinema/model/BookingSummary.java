package com.example.cinema.model;

public class BookingSummary {
    private int id;
    private String movieTitle;
    private String showTime;
    private int childCount;
    private int teenCount;
    private int adultCount;
    private int totalPrice;
    private String seatCodes;
    private String createdAt;

    public BookingSummary(int id, String movieTitle, String showTime,
                          int childCount, int teenCount, int adultCount,
                          int totalPrice, String seatCodes, String createdAt) {
        this.id = id;
        this.movieTitle = movieTitle;
        this.showTime = showTime;
        this.childCount = childCount;
        this.teenCount = teenCount;
        this.adultCount = adultCount;
        this.totalPrice = totalPrice;
        this.seatCodes = seatCodes;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getMovieTitle() {
        return movieTitle;
    }

    public String getShowTime() {
        return showTime;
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

    public int getTotalPrice() {
        return totalPrice;
    }

    public String getSeatCodes() {
        return seatCodes;
    }

    public String getCreatedAt() {
        return createdAt;
    }
}
