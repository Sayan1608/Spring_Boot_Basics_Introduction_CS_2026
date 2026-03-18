package com.cs.introduction;

import com.cs.introduction.impl.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroductionApplication implements CommandLineRunner {
    @Autowired
    NotificationService notificationService;

    public static void main(String[] args) {
        SpringApplication.run(IntroductionApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        notificationService.sendNotification("Hello, this is a test notification!");
    }
}
