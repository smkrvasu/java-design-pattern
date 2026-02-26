package com.smkrvasu.lld.creational.abstractfactory;

public class CreditCardFactory implements CardFactory {
    @Override
    public Card createVisa() {
        return new VisaCreditCard();
    }

    @Override
    public Card createMastercard() {
        return new MastercardCreditCard();
    }
}
