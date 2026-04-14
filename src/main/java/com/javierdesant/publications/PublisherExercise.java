package com.javierdesant.publications;

import com.javierdesant.Exercise;
import com.javierdesant.FactorialsExercise;

public class PublisherExercise implements Exercise {

    @Override
    public void run() {
        PublisherExercise.main(new String[0]);
    }

    public static void main(String[] args) {
        Publication[] publications = {
                new Publication("The Art of Computer Programming", "English", 40.0f),
                new Book("The Girl in the Shell", "Java", 30.0f, "Uncle Bob", "978-0-553-57357-8"),
                new Book("Clean Code", "English", 45.0f, "Robert C. Martin", "978-0-13-235088-4"),
                new Book("Effective Java", "English", 50.0f, "Joshua Bloch", "978-0-12-468599-1"),
                new Book("The Art of Computer Programming", "English", 40.0f, "Bob Dylan?", "978-0-553-57357-8"),
                new Publication("AI: A Modern Approach", "English", 35.0f),
                new Book("Introduction to Algorithms", "English", 60.0f, "Thomas H. Cormen", "978-0-262-03384-8")
        };

        for (Publication p : publications) {
            p.print();
            System.out.println();
        }
    }
}
