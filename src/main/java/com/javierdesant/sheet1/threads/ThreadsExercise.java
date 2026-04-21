package com.javierdesant.sheet1.threads;

import com.javierdesant.Exercise;

import java.util.Scanner;

public class ThreadsExercise implements Exercise {
    private static final String EXIT_COMMAND = "exit";
    private static final Scanner sc = new Scanner(System.in);

    @Override
    public void run() {
        ThreadsExercise.main(new String[0]);
    }

    public static void main(String[] args) {
        int i = 0;

        System.out.println("Type a line to start a new thread");
        System.out.println("Type '" + EXIT_COMMAND + "' to exit");
        System.out.println();

        while (!sc.nextLine().equals("exit")) {
            new MyThread(i++).start();
        }

        System.out.println();
        System.out.println("Goodbye!");

        sc.close();
    }
}
