package com.example.cinema.model;

public class Movie {
    private int id;
    private String title;
    private String rating;
    private String showTime;
    private String posterPath;
    private int childPrice;
    private int teenPrice;
    private int adultPrice;

    public Movie(int id, String title, String rating, String showTime,
                 String posterPath, int childPrice, int teenPrice, int adultPrice) {
        this.id = id;
        this.title = title;
        this.rating = rating;
        this.showTime = showTime;
        this.posterPath = posterPath;
        this.childPrice = childPrice;
        this.teenPrice = teenPrice;
        this.adultPrice = adultPrice;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getRating() {
        return rating;
    }

    public String getShowTime() {
        return showTime;
    }

    public String getPosterPath() {
        return posterPath;
    }

    public int getChildPrice() {
        return childPrice;
    }

    public int getTeenPrice() {
        return teenPrice;
    }

    public int getAdultPrice() {
        return adultPrice;
    }
}
