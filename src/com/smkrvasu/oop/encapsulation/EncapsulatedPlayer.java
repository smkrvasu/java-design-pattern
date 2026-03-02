package com.smkrvasu.oop.encapsulation;

public class EncapsulatedPlayer {

    private String name;
    private int health;
    private String weapon;

    public EncapsulatedPlayer(String name) {
        this(name, 100, "Sword");
    }

    public EncapsulatedPlayer(String name, int health, String weapon) {
        this.name = name;
        this.health = health;
        this.weapon = weapon;
    }

    public void loseHealth(int damage) {
        health -= damage;
        if (health <= 0) {
            System.out.println("Player knocked out of the game");
            health = 0;
        }
    }

    public void restoreHealth(int extraHealth) {
        health += extraHealth;
        if (health > 100) {
            System.out.println("Player restored fully");
            health = 100;
        }
    }

    public int healthRemaining() {
        return health;
    }
}
