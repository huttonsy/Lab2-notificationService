package com.huttonsy.lab2notificationservice.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service("email")
public class EmailNotificationService implements com.huttonsy.lab2notificationservice.service.NotificationService {

    @Override
    public void send(String message) {
        System.out.println("Email: Sending Email: " + message);
    }
}
