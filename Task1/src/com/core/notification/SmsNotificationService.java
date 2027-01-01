package com.core.notification;

import org.springframework.stereotype.Component;

@Component
public class SmsNotificationService implements NotificationService {
    @Override
    public void send(String message) {
        System.out.println(String.format("SMS Notification: %s", message));
    }
}
