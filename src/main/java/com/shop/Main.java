package com.shop;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        PaymentProcessor paymentProcessor = new PaymentProcessor(new CardPayment());

        paymentProcessor.pay(100);

        paymentProcessor.setPaymentStrategy(new PayPalPayment());

        paymentProcessor.pay(100);

        paymentProcessor.setPaymentStrategy(new CryptoPayment());

        paymentProcessor.pay(100);
    }
}
