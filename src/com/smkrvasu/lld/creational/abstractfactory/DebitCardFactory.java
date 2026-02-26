package com.smkrvasu.lld.creational.abstractfactory;

public class DebitCardFactory implements CardFactory {
    @Override
    public Card createVisa() {
        return new VisaDebitCard();
    }

    @Override
    public Card createMastercard() {
        return new MastercardDebitCard();
    }
}
