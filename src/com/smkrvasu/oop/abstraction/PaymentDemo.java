package com.smkrvasu.oop.abstraction;

import java.util.List;

public class PaymentDemo {
    public static void main(String[] args) {
        List<Payment> payments = List.of(
                Payment.createPayment("C", 250.0),
                Payment.createPayment("X", 50.0)
        );

        for (Payment p : payments) {
            p.showPaymentDetails(); // concrete method
            p.pay(); // behaves differently for each type
        }
    }
}
