package com.cs.introduction;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroductionApplication implements CommandLineRunner {
    private final NotificationService notificationService;

    public IntroductionApplication(@Qualifier("smsNotificationService") NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(IntroductionApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        notificationService.sendNotification("Hello, this is a test notification!");
    }
}
