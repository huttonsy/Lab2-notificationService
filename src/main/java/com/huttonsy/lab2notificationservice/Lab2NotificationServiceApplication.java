package com.huttonsy.lab2notificationservice;

import com.huttonsy.lab2notificationservice.manager.NotificationManager;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Lab2NotificationServiceApplication {
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(
                Lab2NotificationServiceApplication.class, args);

        NotificationManager manager = context.getBean(NotificationManager.class);

        manager.sendNotification("Hello, this is a test message!");
    }
}