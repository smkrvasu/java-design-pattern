package com.smkrvasu.lld.structural.adapter;

public class PaymentResponseAdapter {
    public static PaymentResponse adapt(ExternalPaymentResponse external) {
        boolean success = "200".equals(external.status_code);
        return new PaymentResponse(external.transaction_id, success, external.amount_paid);
    }
}
