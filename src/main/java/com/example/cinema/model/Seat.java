package com.example.cinema.model;

public class Seat {
    private int id;
    private String seatCode;
    private String rowName;
    private int seatNumber;
    private boolean reserved;
    private boolean reservedByMe;

    public Seat(int id, String seatCode, String rowName, int seatNumber,
                boolean reserved, boolean reservedByMe) {
        this.id = id;
        this.seatCode = seatCode;
        this.rowName = rowName;
        this.seatNumber = seatNumber;
        this.reserved = reserved;
        this.reservedByMe = reservedByMe;
    }

    public int getId() {
        return id;
    }

    public String getSeatCode() {
        return seatCode;
    }

    public String getRowName() {
        return rowName;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public boolean isAvailable() {
        return !reserved;
    }

    public boolean isReserved() {
        return reserved;
    }

    public boolean isReservedByMe() {
        return reservedByMe;
    }
}
