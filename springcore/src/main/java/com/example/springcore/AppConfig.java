
package com.example.springcore;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("com.example.springcore")
public class AppConfig {

    @Bean
    public User user() {
        return new User("John Doe", 30);
    }

    @Bean
    public PaymentService createPaymentService() {
        return new CardService();
    }

    @Bean
    public OrderService createOrderService(PaymentService paymentService) {
        return new OrderService(paymentService);
    }
}

