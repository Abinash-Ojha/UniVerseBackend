package com.uni.verse.websocket;

import com.uni.verse.DTO.PositionUpdate;
import com.uni.verse.model.UserSession;
import com.uni.verse.service.SessionManager;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Controller;

import java.util.Collection;

@Controller
public class PresenceController {

    private final SessionManager sessionManager;
    private final SimpMessagingTemplate messagingTemplate;

    public PresenceController(SessionManager sessionManager,
                              SimpMessagingTemplate messagingTemplate) {
        this.sessionManager = sessionManager;
        this.messagingTemplate = messagingTemplate;
    }

    // ✅ JOIN → full state
    @MessageMapping("/join")
    @SendTo("/topic/users")
    public Collection<UserSession> join(org.springframework.messaging.Message<?> rawMessage) {

        // 🔥 EXTRACT PRINCIPAL FROM MESSAGE INSTEAD OF PARAMETER
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(rawMessage);

        if (accessor.getUser() == null) {
            throw new IllegalStateException("Principal not resolved on JOIN");
        }

        String email = accessor.getUser().getName();
        String sessionId = accessor.getSessionId();


        // idempotent join
        sessionManager.addUserIfAbsent(email, sessionId);

        return sessionManager.getAllUsers();
    }

    // ✅ MOVE → delta update
    @MessageMapping("/move")
    public void move(
            PositionUpdate update,
            org.springframework.messaging.Message<?> rawMessage
    ) {
        // 🔥 EXTRACT PRINCIPAL FROM MESSAGE
        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(rawMessage);

        if (accessor.getUser() == null) return;

        String email = accessor.getUser().getName();

        sessionManager.updatePosition(
                email,
                update.getX(),
                update.getY()
        );

        // broadcast movement
        messagingTemplate.convertAndSend(
                "/topic/move",
                new PositionUpdate(email, update.getX(), update.getY())
        );
    }
}