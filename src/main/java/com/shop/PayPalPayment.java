package com.shop;

public class PayPalPayment implements PaymentStrategy {
    @Override
    public void pay(int value) {
        System.out.println("payment paypal: " + value);
    }
}
