package com.smkrvasu.oop.encapsulation;

public class PlayDemo {
    public static void main(String[] args) {
        System.out.println("=== Player (no encapsulation) ===");
        Player player = new Player();
        player.name = "Tim";
        player.health = 20;
        player.weapon = "Sword";

        player.loseHealth(10);
        System.out.println("health remaining " + player.healthRemaining());

        player.loseHealth(11);
        System.out.println("health remaining " + player.healthRemaining());

        // Integrity breaks
        player.health = 200;
        System.out.println("health remaining " + player.healthRemaining());

        EncapsulatedPlayer ePlayer = new EncapsulatedPlayer("Tim");
        System.out.println("health remaining " + ePlayer.healthRemaining());
        ePlayer.loseHealth(50);
        ePlayer.restoreHealth(200); // capped at MAX_HEALTH
        System.out.println("health remaining " + ePlayer.healthRemaining());
    }
}
