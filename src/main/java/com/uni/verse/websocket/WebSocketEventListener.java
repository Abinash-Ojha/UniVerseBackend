package com.uni.verse.websocket;
import com.uni.verse.model.UserSession;
import com.uni.verse.service.SessionManager;
import org.springframework.context.event.EventListener;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.messaging.SessionDisconnectEvent;

@Component
public class WebSocketEventListener {

    private final SessionManager sessionManager;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketEventListener(SessionManager sessionManager,
                                  SimpMessagingTemplate messagingTemplate) {
        this.sessionManager = sessionManager;
        this.messagingTemplate = messagingTemplate;
    }

    @EventListener
    public void handleDisconnect(SessionDisconnectEvent event) {

        StompHeaderAccessor accessor = StompHeaderAccessor.wrap(event.getMessage());
        String sessionId = accessor.getSessionId();

        UserSession removed = sessionManager.removeBySessionId(sessionId);

        if (removed != null) {


            // broadcast updated user list
            messagingTemplate.convertAndSend(
                    "/topic/users",
                    sessionManager.getAllUsers()
            );
        }
    }
}
