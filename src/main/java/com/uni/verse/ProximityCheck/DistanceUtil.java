package com.uni.verse.ProximityCheck;

import com.uni.verse.model.UserSession;

public class DistanceUtil {

    public static double distance(UserSession a, UserSession b) {
        double dx = a.getX() - b.getX();
        double dy = a.getY() - b.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }
}

