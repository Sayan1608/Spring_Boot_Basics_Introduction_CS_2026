package com.cs.introduction;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Bean
    @Scope(value = "prototype")
//    @Scope(value = "singleton")
    public PaymentService paymentService(){
        System.out.println("Creating PaymentService Bean");
        return new PaymentService();
    }

}
