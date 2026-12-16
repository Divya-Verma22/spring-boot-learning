package com.example.springcore.paymnt;

public class UpiService implements PaymentService {

    @Override
    public void pay() {
        System.out.println("Payment processed successfully! via UPI");
    }
}