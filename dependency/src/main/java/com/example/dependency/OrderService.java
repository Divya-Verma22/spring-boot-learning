package com.example.dependency;

import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Scope;

@Component
@Scope("prototype") //lazy initialization
// @Scope("singleton") //eager initialization
public class OrderService {
    
    public OrderService() {
        System.out.println("OrderService instance created");
    }

    public void processOrder() {
        System.out.println("Processing order");
    }
}