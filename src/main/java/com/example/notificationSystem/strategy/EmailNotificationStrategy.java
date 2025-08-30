package com.example.notificationSystem.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class EmailNotificationStrategy implements NotificationStrategy {

    private final String emailConfig;

    @Autowired
    public EmailNotificationStrategy(@Value("#{emailConfig}") String emailConfig) {
        this.emailConfig = emailConfig;
    }

    @Override
    public String sendNotification(com.example.notificationSystem.model.Message message) {
        return String.format("Email sent to: %s with content: %s. [Config: %s]", 
                message.getTo(), message.getContent(), emailConfig);
    }

    @Override
    public String getType() {
        return "email";
    }
}