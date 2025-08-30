package com.example.notificationSystem.facade;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.notificationSystem.strategy.NotificationStrategy;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class NotificationFacade {

    private final Map<String, NotificationStrategy> strategies;

    @Autowired
    public NotificationFacade(List<NotificationStrategy> strategyList) {
        this.strategies = strategyList.stream()
                .collect(Collectors.toMap(NotificationStrategy::getType, strategy -> strategy));
    }

    public String sendNotification(com.example.notificationSystem.model.Message message) {
        NotificationStrategy strategy = strategies.get(message.getType().toLowerCase());
        if (strategy == null) {
            throw new IllegalArgumentException("Invalid notification type: " + message.getType());
        }
        return strategy.sendNotification(message);
    }
}