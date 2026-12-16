package com.example.springcore.paymnt;
import com.example.springcore.paymnt.PaymentService;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;
import org.springframework.beans.factory.annotation.Qualifier;

// @Component
// @Primary
// @Qualifier
public class CardService implements PaymentService{
    @Override 
    public void pay(){
        System.out.println("Payment processed successfully! via Card");

    }
}
