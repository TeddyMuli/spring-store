package com.example.store.tutorial;

import org.springframework.stereotype.Component;

@Component
public class PaypalPaymentService implements  PaymentService {
    @Override
    public void processPayment(double amount) {
        System.out.println("PAYPAL");
        System.out.println("Amount: " + amount + " paid");
    }
}
