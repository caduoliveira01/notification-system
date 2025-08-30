package com.example.notificationSystem.strategy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SMSNotificationStrategy implements NotificationStrategy {

    private final String smsConfig;

    @Autowired
    public SMSNotificationStrategy(@Value("#{smsConfig}") String smsConfig) {
        this.smsConfig = smsConfig;
    }

    @Override
    public String sendNotification(com.example.notificationSystem.model.Message message) {
        return String.format("SMS sent to: %s with content: %s. [Config: %s]", 
                message.getTo(), message.getContent(), smsConfig);
    }

    @Override
    public String getType() {
        return "sms";
    }
}