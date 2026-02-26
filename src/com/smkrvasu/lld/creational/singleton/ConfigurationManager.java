package com.smkrvasu.lld.creational.singleton;

public class ConfigurationManager {

    // when we have to create only one instance of a class
    // loaded once, stored once, access globally
    private static volatile ConfigurationManager instance;

    private ConfigurationManager() {
        // load properties
    }

    public static ConfigurationManager getInstance() {
        if (instance == null) {
            synchronized (ConfigurationManager.class) {
                if (instance == null) {
                    instance = new ConfigurationManager();
                }
            }
        }
        return instance;
    }
}
