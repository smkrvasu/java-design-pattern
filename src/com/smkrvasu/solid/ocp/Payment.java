package com.smkrvasu.solid.ocp;

public interface Payment {
//    Problem
//    void processPayment(String type) {
//        if (type.equals("CreditCard")) { /* logic */ }
//        else if (type.equals("PayPal")) { /* logic */ }
//    }

    void pay(double amount);
}
