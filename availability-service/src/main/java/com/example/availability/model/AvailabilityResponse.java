package com.example.availability.web;

public class AvailabilityResponse {
    private String date;
    private boolean available;
    private String message;

    public AvailabilityResponse() {
    }

    public AvailabilityResponse(String date, boolean available, String message) {
        this.date = date;
        this.available = available;
        this.message = message;
    }

    public AvailabilityResponse(boolean available) {
        this.available = available;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
