package com.core.notification;

import org.springframework.stereotype.Component;

@Component
public class EmailNotificationService implements NotificationService{
    @Override
    public void send(String message) {
        System.out.println(String.format("Email Notification: %s", message));
    }
}
