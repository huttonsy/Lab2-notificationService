package com.huttonsy.lab2notificationservice.service;

import org.springframework.stereotype.Service;

@Service("sms")
public class SMSNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println("SMS: Sending SMS: " + message);
    }
}