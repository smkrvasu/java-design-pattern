package com.smkrvasu.lld.behavioral.observer;

import java.util.ArrayList;
import java.util.List;

public class User implements Subject {
    private final String name;
    private List<Observer> followers;

    public User(String name) {
        this.name = name;
        this.followers = new ArrayList<>();
    }

    @Override
    public void registerObserver(Observer o) {
        followers.add(o);
    }

    @Override
    public void notifyObservers(String post) {
        for (Observer f : followers)
            f.update(name, post);
    }

    public void postUpdate(String post) {
        System.out.println(name + " posted: " + post);
        notifyObservers(post);
    }
}
