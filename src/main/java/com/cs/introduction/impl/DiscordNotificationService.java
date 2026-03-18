package com.cs.introduction.impl;

import com.cs.introduction.NotificationService;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
//@ConditionalOnProperty(name = "notification.service.type", havingValue = "discord")
public class DiscordNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Discord notification: " + message);
    }
}
