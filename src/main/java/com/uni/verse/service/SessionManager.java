package com.uni.verse.service;

import com.uni.verse.model.UserSession;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class SessionManager {

    private final Map<String, UserSession> sessions = new ConcurrentHashMap<>();
    private final Map<String, String> sessionIdToUserId = new ConcurrentHashMap<>();

    public UserSession addUserIfAbsent(String userId, String sessionId) {
        if (userId == null || sessionId == null) return null;

        UserSession session = sessions.computeIfAbsent(userId, id -> {
            double x = Math.random() * 800 + 100;
            double y = Math.random() * 800 + 100;
            return new UserSession(id, x, y);
        });

        sessionIdToUserId.put(sessionId, userId);
        return session;
    }

    public void updatePosition(String userId, double x, double y) {
        UserSession session = sessions.get(userId);
        if (session != null) {
            session.setX(x);
            session.setY(y);
        }
    }

    public UserSession removeBySessionId(String sessionId) {
        String userId = sessionIdToUserId.remove(sessionId);
        if (userId != null) {
            return sessions.remove(userId);
        }
        return null;
    }

    public UserSession getUser(String userId) {
        return sessions.get(userId);
    }

    public Collection<UserSession> getAllUsers() {
        return sessions.values();
    }

    public void removeUser(String userId) {
        sessions.remove(userId);
    }
}
