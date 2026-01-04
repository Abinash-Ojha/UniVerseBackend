package com.uni.verse.model;

public class UserSession {
    private String userId;
    private double x;
    private double y;

    public UserSession(String userId, double x, double y) {
        this.userId = userId;
        this.x = x;
        this.y = y;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }
}
