package com.cs.introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class IntroductionApplication implements CommandLineRunner {
//    private final NotificationService notificationService;

    @Autowired
    Map<String, NotificationService> notificationServices = new HashMap<>();

//    public IntroductionApplication(NotificationService notificationService) {
//        this.notificationService = notificationService;
//    }

    public static void main(String[] args) {
        SpringApplication.run(IntroductionApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
//        notificationService.sendNotification("Hello, this is a test notification!");

        System.out.println("Available notification services:");
       notificationServices.forEach((name, service) -> {
           System.out.println("- " + name);
           service.sendNotification("hello");
       });

    }
}
