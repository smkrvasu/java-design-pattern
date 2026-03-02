package com.smkrvasu.oop.abstraction;

public abstract class Payment {
    private final double amount;

    public Payment(double amount) {
        this.amount = amount;
    }

    // Abstract behavior
    public abstract void pay();

    // Concrete method: shared behavior, exposed
    public void showPaymentDetails() {
        System.out.println("Amount to pay: $" + amount);
    }

    public double getAmount() {
        return amount;
    }

    // Factory method → returns abstract Payment reference
    public static Payment createPayment(String type, double amount) {
        return switch (type.toUpperCase().charAt(0)) {
            case 'C' -> new CardPayment(amount);
            default -> new CashPayment(amount);
        };
    }
}

class CardPayment extends Payment {
    public CardPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paying $" + getAmount() + " using Card");
        System.out.println("Processing fee: $" + getAmount() * 0.02);
        System.out.println("Card payment completed.\n");
    }
}

class CashPayment extends Payment {
    public CashPayment(double amount) {
        super(amount);
    }

    @Override
    public void pay() {
        System.out.println("Paying $" + getAmount() + " in cash");
        System.out.println("Cash payment completed.\n");
    }
}