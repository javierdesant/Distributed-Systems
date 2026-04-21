package com.javierdesant.sheet2.displays;

import com.javierdesant.Exercise;
import com.javierdesant.sheet1.publications.Book;
import com.javierdesant.sheet1.publications.Publication;

public class DisplayerExercise implements Exercise {
    public static void main(String[] args) {
        for (Display d : getDisplayArray()) {
            d.print();
            System.out.println();
        }
    }

    public static Display[] getDisplayArray() {
        return new Display[]{
                new Publication("The Art of Computer Programming", "English", 40.0f),
                new Book("The Girl in the Shell", "Java", 30.0f, "Uncle Bob", "978-0-553-57357-8"),
                new Car("Blue", 200, 1400.75f),
                new Book("Clean Code", "English", 45.0f, "Robert C. Martin", "978-0-13-235088-4"),
                new Book("Effective Java", "English", 50.0f, "Joshua Bloch", "978-0-12-468599-1"),
                new Car("Black", 300, 1600.3f),
                new Book("The Art of Computer Programming", "English", 40.0f, "Bob Dylan?", "978-0-553-57357-8"),
                new Car("White", 100, 1000.8f),
                new Publication("AI: A Modern Approach", "English", 35.0f),
                new Book("Introduction to Algorithms", "English", 60.0f, "Thomas H. Cormen", "978-0-262-03384-8")
        };
    }

    @Override
    public void run() {
        DisplayerExercise.main(new String[0]);
    }
}
