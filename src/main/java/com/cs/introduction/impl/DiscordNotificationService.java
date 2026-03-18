package com.cs.introduction.impl;

import com.cs.introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Qualifier("discordNotificationService")
public class DiscordNotificationService implements NotificationService {
    @Override
    public void sendNotification(String message) {
        System.out.println("Sending Discord notification: " + message);
    }
}
