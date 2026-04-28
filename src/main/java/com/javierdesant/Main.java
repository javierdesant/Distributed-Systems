package com.javierdesant;

import com.javierdesant.sheet1.CommandsExercise;
import com.javierdesant.sheet1.FactorialsExercise;
import com.javierdesant.sheet1.publications.PublisherExercise;
import com.javierdesant.sheet1.threads.ThreadsExercise;
import com.javierdesant.sheet2.displays.DisplayerExercise;
import com.javierdesant.sheet2.serialization.IOExercise;
import com.javierdesant.sheet3.HousingExercise;

import java.io.IOException;
import java.util.LinkedList;
import java.util.List;

public class Main {
    private static final int FIRST_EXERCISE_NUMBER = 1;
    private static final int FIRST_SHEET_NUMBER = 1;

    public static void main(String[] args) throws IOException {
        List<List<Exercise>> exercises = getExercises();

        System.out.println(" ### Java Exercises ### ");
        System.out.println();
        System.out.println();

        for (List<Exercise> sheet : exercises) {
            System.out.println(" ## Sheet " + (exercises.indexOf(sheet) + FIRST_SHEET_NUMBER) + " ## ");
            System.out.println();

            for (Exercise exercise : sheet) {
                int i = sheet.indexOf(exercise) + FIRST_EXERCISE_NUMBER;
                System.out.println("Exercise " + i + ":");
                exercise.run();
                System.out.println();
            }

            System.out.println();
        }

        System.out.println();
        System.out.println(" ### Done! ### ");

        System.in.close();
    }

    private static List<List<Exercise>> getExercises() {
        List<List<Exercise>> exercises = new LinkedList<>();
        exercises.add(sheet1());
        exercises.add(sheet2());
        exercises.add(sheet3());

        return exercises;
    }

    private static List<Exercise> sheet1() {
        List<Exercise> exercises = new LinkedList<>();
        exercises.add(new FactorialsExercise());
        exercises.add(new PublisherExercise());
        exercises.add(new CommandsExercise());
        exercises.add(new ThreadsExercise());

        return exercises;
    }

    private static List<Exercise> sheet2() {
        List<Exercise> exercises = new LinkedList<>();
        exercises.add(new DisplayerExercise());
        exercises.add(new IOExercise());

        return exercises;
    }

    private static List<Exercise> sheet3() {
        List<Exercise> exercises = new LinkedList<>();
        exercises.add(new HousingExercise());

        return exercises;
    }
}