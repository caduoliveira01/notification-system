package com.example.notificationSystem.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PushNotificationStrategy implements NotificationStrategy {

    private final String pushConfig;

    @Autowired
    public PushNotificationStrategy(@Value("#{pushConfig}") String pushConfig) {
        this.pushConfig = pushConfig;
    }

    @Override
    public String sendNotification(com.example.notificationSystem.model.Message message) {
        return String.format("Push notification sent to: %s with content: %s. [Config: %s]", 
                message.getTo(), message.getContent(), pushConfig);
    }

    @Override
    public String getType() {
        return "push";
    }
}