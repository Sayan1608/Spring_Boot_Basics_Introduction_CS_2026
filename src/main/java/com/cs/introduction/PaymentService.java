package com.cs.introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope(value = "prototype")
public class PaymentService {

    public void pay(){
        System.out.println("Paying...");
    }

    @PostConstruct
    public void init(){
        System.out.println("PaymentService initialized");
    }

    @PreDestroy
    public void destroy(){
        System.out.println("PaymentService destroyed");
    }
}
