package com.smkrvasu.oop.inheritance;

public class Dog extends Animal {

    public static void makeNoise(String sound) {
        System.out.println("Dog Bow");
    }

    public void move(String move) {
        System.out.println("Dog run");
    }

    public static void main(String[] args) {
        Dog.makeNoise();
        Dog.makeNoise("bow");

        Dog d = new Dog();
        d.move();
        d.move("run");
    }
}
