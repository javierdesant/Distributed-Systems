package com.javierdesant;

import com.javierdesant.sheet1.CommandsExercise;
import com.javierdesant.sheet1.FactorialsExercise;
import com.javierdesant.sheet1.publications.PublisherExercise;
import com.javierdesant.sheet1.threads.ThreadsExercise;

import java.util.LinkedList;
import java.util.List;

public class Main {
    private static final int FIRST_EXERCISE_NUMBER = 1;

    public static void main(String[] args) {
        List<Exercise> exercises = getExercises();

        System.out.println(" ### Java Exercises - Sheet 1 ### ");
        System.out.println();
        System.out.println();

        for (Exercise exercise : exercises) {
            int i = exercises.indexOf(exercise) + FIRST_EXERCISE_NUMBER;
            System.out.println("Exercise " + i + ":");
            exercise.run();
            System.out.println();
        }

        System.out.println();
        System.out.println(" ### Done! ### ");
    }

    private static List<Exercise> getExercises() {
        List<Exercise> exercises = new LinkedList<>();
        exercises.add(new FactorialsExercise());
        exercises.add(new PublisherExercise());
        exercises.add(new CommandsExercise());
        exercises.add(new ThreadsExercise());

        return exercises;
    }
}