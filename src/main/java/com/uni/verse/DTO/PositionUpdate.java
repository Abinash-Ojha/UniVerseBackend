package com.uni.verse.DTO;

public class PositionUpdate {
    private String userId;
    private double x;
    private double y;

    // 🔥 REQUIRED: No-arg constructor for Jackson deserialization
    public PositionUpdate() {}

    // Constructor with all fields
    public PositionUpdate(String userId, double x, double y) {
        this.userId = userId;
        this.x = x;
        this.y = y;
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    // 🔥 REQUIRED: Setters for Jackson deserialization
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
}