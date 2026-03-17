package com.shop;

public class CryptoPayment implements PaymentStrategy{
    @Override
    public void pay(int value) {
        System.out.println("payment crypto:  " + value);
    }
}
