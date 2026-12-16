package com.example.springcore;

import com.example.springcore.paymnt.PaymentService;

public class OrderService {

    private final PaymentService paymentService;

    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void placeOrder() {
        paymentService.pay();
        System.out.println("Order placed successfully!");
    }
}