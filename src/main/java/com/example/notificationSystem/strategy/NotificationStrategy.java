package com.example.notificationSystem.strategy;

import com.example.notificationSystem.model.Message;

public interface NotificationStrategy {
    String sendNotification(Message message);
    String getType();
}