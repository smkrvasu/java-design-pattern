package com.smkrvasu.lld.behavioral.observer;

public class Demo {
    public static void main(String[] args) {
        User alice = new User("Alice");
        Observer bob = new EmailAlert("Bob");
        Observer charlie = new EmailAlert("Charlie");

        alice.registerObserver(bob);
        alice.registerObserver(charlie);

        alice.postUpdate("Hello");
    }
}
