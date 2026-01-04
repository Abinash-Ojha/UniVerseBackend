package com.uni.verse.DTO;
public class ChatMessage {
    private String from;
    private String content;

    public ChatMessage(String from, String content) {
        this.from = from;
        this.content = content;
    }

    public String getFrom() {
        return from;
    }

    public String getContent() {
        return content;
    }
}

