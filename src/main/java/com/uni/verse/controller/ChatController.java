package com.uni.verse.controller;

import com.uni.verse.DTO.ChatMessage;
import com.uni.verse.DTO.PrivateMessage;
import com.uni.verse.ProximityCheck.DistanceUtil;
import com.uni.verse.model.UserSession;
import com.uni.verse.service.SessionManager;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private static final double CHAT_RADIUS = 50.0;

    private final SessionManager sessionManager;
    private final SimpMessagingTemplate messagingTemplate;

    public ChatController(SessionManager sessionManager,
                          SimpMessagingTemplate messagingTemplate) {
        this.sessionManager = sessionManager;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.private")
    public void privateChat(
            PrivateMessage message,
            org.springframework.messaging.Message<?> rawMessage
    ) {
        StompHeaderAccessor accessor =
                StompHeaderAccessor.wrap(rawMessage);

        // 🔐 SAFE principal extraction
        if (accessor.getUser() == null) return;
        String fromEmail = accessor.getUser().getName();

        UserSession sender = sessionManager.getUser(fromEmail);
        UserSession receiver = sessionManager.getUser(message.getTo());

        if (sender == null || receiver == null) return;

        double distance = DistanceUtil.distance(sender, receiver);
        if (distance > CHAT_RADIUS) return;

        ChatMessage payload =
                new ChatMessage(fromEmail, message.getContent());

        messagingTemplate.convertAndSendToUser(
                receiver.getUserId(),
                "/queue/private",
                payload
        );

        System.out.println(
                "PRIVATE MSG from " + fromEmail +
                        " to " + receiver.getUserId() +
                        " : " + message.getContent()
        );
    }

}
