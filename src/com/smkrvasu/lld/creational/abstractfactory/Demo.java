package com.smkrvasu.lld.creational.abstractfactory;

public class Demo {
    // too many if else on type
    // depends on concrete class
    // encapsulate family
    // works only with factory
    // factory of factory

    public static void main(String[] args) {
        PaymentService creditCardService = new PaymentService(new CreditCardFactory());
        creditCardService.processVisa();
        creditCardService.processMastercard();

        PaymentService debitCardService = new PaymentService(new DebitCardFactory());
        debitCardService.processVisa();
        debitCardService.processMastercard();
    }
}
