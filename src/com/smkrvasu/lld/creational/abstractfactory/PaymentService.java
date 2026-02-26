package com.smkrvasu.lld.creational.abstractfactory;

public class PaymentService {
    private final CardFactory factory;

    public PaymentService(CardFactory factory) {
        this.factory = factory;
    }

    public void processVisa() {
        Card card = factory.createVisa();
        card.validate();
    }

    public void processMastercard() {
        Card card = factory.createMastercard();
        card.validate();
    }
}
