package com.example.component;

import org.springframework.stereotype.Component;

/**
 * SMS implementation of NotificationService
 * Bean name: "smsNotificationService" (default is class name with first letter lowercase)
 */
@Component
public class SmsNotificationService implements NotificationService {
    
    @Override
    public void sendNotification(String message) {
        System.out.println("📱 SMS Notification: " + message);
    }
}
