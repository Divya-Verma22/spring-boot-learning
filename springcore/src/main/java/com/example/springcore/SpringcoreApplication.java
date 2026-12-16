package com.example.springcore;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;


import com.example.demo.CartService;

@SpringBootApplication
public class SpringcoreApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringcoreApplication.class, args);

        User user = context.getBean(User.class);

        // System.out.println("Name: " + user.getName());
        // System.out.println("Age: " + user.getAge());


        // CartService from JAR
        // CartService cartService = context.getBean(CartService.class);
        // cartService.addToCart();


        // Dependency Injection using Spring Framework

        // ApplicationContext context =
        //         new AnnotationConfigApplicationContext(AppConfig.class);

        OrderService orderService = context.getBean(OrderService.class);
        orderService.placeOrder();

        // PaymentService paymentService =
        //         context.getBean(PaymentService.class);
        // paymentService.pay();


        // Dependency Injection without Spring

        // PaymentService payment = new PaymentService();
        // OrderService order = new OrderService(payment);
        // order.placeOrder();


        // Reflection in Java

        // Class<Student> s1 = Student.class;

        // System.out.println(s1.getName());
        // System.out.println(s1.getPackageName());
        // System.out.println(s1);
    }
}

class Student {

    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void attendance() {
    }

    public void student() {
    }
}