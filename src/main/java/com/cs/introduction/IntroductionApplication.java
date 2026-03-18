package com.cs.introduction;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IntroductionApplication implements CommandLineRunner {

    @Autowired
    PaymentService paymentService;

    @Autowired
    PaymentService paymentService1;

    public static void main(String[] args) {
        SpringApplication.run(IntroductionApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        paymentService.pay();
        System.out.println(paymentService.hashCode());
        System.out.println(paymentService1.hashCode());
    }
}
