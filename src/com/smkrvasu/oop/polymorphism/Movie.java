package com.smkrvasu.oop.polymorphism;

public class Movie {

    private String title;

    public Movie(String title) {
        this.title = title;
    }

    public void watchMovie() {
        System.out.println("This is generic movie");
    }

    // Factory method to create polymorphic Movie objects
    public static Movie getMovie(String type, String title) {
        return switch (type.toUpperCase().charAt(0)) {
            case 'A' -> new Action(title);
            case 'C' -> new Comedy(title);
            default -> new Movie(title);
        };
    }

    public String getTitle() {
        return title;
    }
}

class Action extends Movie {

    public Action(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        System.out.println("Watching action movie: " + getTitle());
    }
}

class Comedy extends Movie {

    public Comedy(String title) {
        super(title);
    }

    @Override
    public void watchMovie() {
        System.out.println("Watching comedy movie: " + getTitle());
    }
}