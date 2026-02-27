package com.smkrvasu.solid.lsp;

import com.smkrvasu.solid.ocp.Payment;

public class CashOnDelivery implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("COD payment on delivery");
    }
}
