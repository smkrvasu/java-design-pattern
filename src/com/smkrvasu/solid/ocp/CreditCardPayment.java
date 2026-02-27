package com.smkrvasu.solid.ocp;

public class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by Credit Card");
    }
}
