package com.javierdesant.sheet1;

import com.javierdesant.Exercise;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class CommandsExercise implements Exercise {
    public static final String COMMAND_EXIT = "exit";
    private static final Scanner sc = new Scanner(System.in);
    private static final Set<String> inputSet = new HashSet<>();

    @Override
    public void run() {
        CommandsExercise.main(new String[0]);
    }

    public static void main(String[] args) {
        String input = "";

        System.out.println("Type '" + COMMAND_EXIT + "' to exit");
        System.out.println("Type something! (Repeated input will be ignored)");

        while (!input.equals(COMMAND_EXIT)) {
            System.out.print(" ? ");
            input = sc.nextLine();
            inputSet.add(input.trim());
        }

        System.out.println("You typed:");
        inputSet.forEach(s -> System.out.println(" > " + s));
    }
}
