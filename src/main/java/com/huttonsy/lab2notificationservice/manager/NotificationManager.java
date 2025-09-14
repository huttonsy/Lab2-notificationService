package com.huttonsy.lab2notificationservice.manager;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import com.huttonsy.lab2notificationservice.service.NotificationService;

@Component
public class NotificationManager {

    private final NotificationService notificationService;

    @Autowired
    public NotificationManager(@Qualifier("sms") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void sendNotification(String message) {
        notificationService.send(message);
    }
}