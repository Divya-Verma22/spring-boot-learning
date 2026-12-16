package com.example.dependency;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class DependencyApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService order1 =
                context.getBean("orderService1", OrderService.class);

        OrderService order2 =
                context.getBean("orderService2", OrderService.class);

        System.out.println(
                "Are order1 and order2 the same instance? "
                + (order1 == order2)
        );
    }
}