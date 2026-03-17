package com.shop;

public class CardPayment implements PaymentStrategy {
    @Override
    public void pay(int value) {
        System.out.println("card payment: " + value);
    }
}
