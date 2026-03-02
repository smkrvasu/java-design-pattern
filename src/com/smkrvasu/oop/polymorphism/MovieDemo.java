package com.smkrvasu.oop.polymorphism;

import java.util.List;
import java.util.Scanner;

public class MovieDemo {
    public static void main(String[] args) {

        // Demonstrate polymorphism with direct subclass objects
        Movie m1 = new Action("Mission Impossible");
        Movie c1 = new Comedy("The Mask");

        List<Movie> movies = List.of(m1, c1);
        for (Movie m : movies) {
            m.watchMovie(); // dynamic dispatch
        }

        // Demonstrate polymorphism via factory
        Scanner sc = new Scanner(System.in);
        System.out.println("\nEnter movie type (A for Action, C for Comedy, others for Generic):");
        String type = sc.nextLine();

        Movie movie = Movie.getMovie(type, "Interstellar");
        System.out.println("\n=== Watching movie from factory ===");
        movie.watchMovie();
    }
}
