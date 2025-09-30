package com.example.component;

import org.springframework.stereotype.Component;

/**
 * Push notification implementation of NotificationService
 * Bean name: "pushNotificationService"
 */
@Component
public class PushNotificationService implements NotificationService {
    
    @Override
    public void sendNotification(String message) {
        System.out.println("🔔 Push Notification: " + message);
    }
}
