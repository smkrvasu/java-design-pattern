package com.smkrvasu.lld.structural.adapter;

public class OrderService {
    public void processPayment() {
        ExternalPaymentResponse external = new ExternalPaymentResponse();
        external.transaction_id = "001";
        external.status_code = "200";
        external.amount_paid = 100;

        PaymentResponse response = PaymentResponseAdapter.adapt(external);
    }
}
