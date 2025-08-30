package com.example.notificationSystem.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final com.example.notificationSystem.facade.NotificationFacade notificationFacade;

    @Autowired
    public NotificationController(com.example.notificationSystem.facade.NotificationFacade notificationFacade) {
        this.notificationFacade = notificationFacade;
    }

    @PostMapping
    public ResponseEntity<String> sendNotification(@Valid @RequestBody com.example.notificationSystem.model.Message message) {
        try {
            String result = notificationFacade.sendNotification(message);
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}