package com.smkrvasu.lld.behavioral.observer;

public class EmailAlert implements Observer {
    private final String followerName;

    public EmailAlert(String followerName) {
        this.followerName = followerName;
    }

    @Override
    public void update(String user, String post) {
        System.out.println("EmailAlert - " + followerName + " notified: " + user + " posted '" + post + "'");
    }
}
