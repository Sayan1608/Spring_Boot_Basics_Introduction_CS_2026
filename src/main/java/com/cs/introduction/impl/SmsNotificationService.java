package com.cs.introduction.impl;

import com.cs.introduction.NotificationService;

public class SmsNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending SMS notification: " + message);
    }
}
