package com.smkrvasu.lld.behavioral.observer;

public interface Subject {
    void registerObserver(Observer o);

    void notifyObservers(String post);
}
