package com.example.dependency;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Configuration 
@Component 
public class AppConfig {
    //steps. rules
    @Bean 
    public OrderService OrderService1() {
        return new OrderService();
    }
    @Bean 
    public OrderService OrderService2() {
        return new OrderService();
    }
}
