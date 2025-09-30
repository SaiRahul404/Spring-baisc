package com.example.service;

import com.example.component.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Service demonstrating @Qualifier and @Value annotations
 */
@Service
public class NotificationManager {
    
    /**
     * @Qualifier - Specifies which bean to inject when multiple candidates exist
     * 
     * The Problem:
     * - We have 2 implementations of NotificationService: SmsNotificationService and PushNotificationService
     * - Without @Qualifier, Spring doesn't know which one to inject (causes error)
     * 
     * The Solution:
     * - Use @Qualifier to specify the bean name
     * - Bean names are camelCase class names by default
     * 
     * Usage:
     * @Autowired
     * @Qualifier("beanName")
     * private InterfaceType fieldName;
     */
    @Autowired
    @Qualifier("smsNotificationService")
    private NotificationService smsService;
    
    @Autowired
    @Qualifier("pushNotificationService")
    private NotificationService pushService;
    
    /**
     * @Value - Injects values from application.properties or environment variables
     * 
     * What it does:
     * - Reads property values from configuration files
     * - Supports default values using ":"
     * - Can inject primitive types, Strings, and complex objects
     * 
     * Common Usage:
     * @Value("${property.name}")           - From application.properties
     * @Value("${property.name:default}")   - With default value
     * @Value("#{systemProperties['key']}")  - System properties
     * @Value("${my.list}")                 - Can inject lists
     * 
     * Example in application.properties:
     * app.name=My Application
     * app.version=1.0.0
     * notification.enabled=true
     */
    @Value("${app.name:Spring Boot Demo}")
    private String appName;
    
    @Value("${app.version:1.0}")
    private String appVersion;
    
    @Value("${notification.enabled:true}")
    private boolean notificationEnabled;
    
    @Value("${max.notifications:100}")
    private int maxNotifications;
    
    // Methods demonstrating usage
    
    public void sendViaSms(String message) {
        if (notificationEnabled) {
            System.out.println("Application: " + appName + " v" + appVersion);
            smsService.sendNotification(message);
        } else {
            System.out.println("Notifications are disabled in configuration");
        }
    }
    
    public void sendViaPush(String message) {
        if (notificationEnabled) {
            System.out.println("Application: " + appName + " v" + appVersion);
            pushService.sendNotification(message);
        } else {
            System.out.println("Notifications are disabled in configuration");
        }
    }
    
    public void sendBoth(String message) {
        System.out.println("\n📢 Broadcasting notification from " + appName + ":");
        System.out.println("Max notifications allowed: " + maxNotifications);
        sendViaSms(message);
        sendViaPush(message);
    }
    
    public void displayConfiguration() {
        System.out.println("\n===========================================");
        System.out.println("CONFIGURATION VALUES (@Value):");
        System.out.println("===========================================");
        System.out.println("App Name: " + appName);
        System.out.println("App Version: " + appVersion);
        System.out.println("Notifications Enabled: " + notificationEnabled);
        System.out.println("Max Notifications: " + maxNotifications);
        System.out.println("===========================================\n");
    }
}
