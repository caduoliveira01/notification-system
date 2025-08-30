package com.example.notificationSystem.model;

import jakarta.validation.constraints.NotBlank;

public class Message {
    @NotBlank(message = "Destination is required")
    private String to;
    
    @NotBlank(message = "Content is required")
    private String content;
    
    @NotBlank(message = "Type is required")
    private String type; // "email", "sms", "push"

    // Construtores
    public Message() {
    }

    public Message(String to, String content, String type) {
        this.to = to;
        this.content = content;
        this.type = type;
    }

    // Getters e Setters
    public String getTo() {
        return to;
    }

    public void setTo(String to) {
        this.to = to;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}