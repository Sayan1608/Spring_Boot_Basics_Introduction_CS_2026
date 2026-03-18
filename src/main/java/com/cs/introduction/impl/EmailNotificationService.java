package com.cs.introduction.impl;

import com.cs.introduction.NotificationService;

public class EmailNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending email notification: " + message);
    }
}
