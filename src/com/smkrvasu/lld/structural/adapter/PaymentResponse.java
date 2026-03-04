package com.smkrvasu.lld.structural.adapter;

public class PaymentResponse {
    private String transactionId;
    private boolean success;
    private double amount;

    public PaymentResponse(String transactionId, boolean success, double amount) {
        this.transactionId = transactionId;
        this.success = success;
        this.amount = amount;
    }
}
