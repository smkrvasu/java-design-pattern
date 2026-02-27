package com.smkrvasu.solid.ocp;

public class DebitCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid by Debit Card");
    }
}
