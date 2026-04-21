package com.javierdesant.sheet1.threads;

import com.javierdesant.Exercise;

import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;

import static java.lang.Thread.sleep;

public class ThreadsExercise implements Exercise {
    private static final String EXIT_COMMAND = "exit";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws InterruptedException {
        int i = 0;

        List<Thread> threads = new LinkedList<>();

        System.out.println("Type a line to start a new thread");
        System.out.println("Type '" + EXIT_COMMAND + "' to exit");
        System.out.println();

        while (!sc.nextLine().equals("exit")) {
            Thread thread = new MyThread(i++);
            thread.start();
            threads.add(thread);
        }

        threads.forEach(Thread::interrupt);

        sleep(3000);    // FIXME ?
        System.out.println();
        System.out.println("Goodbye!");
    }

    @Override
    public void run() {
        try {
            ThreadsExercise.main(new String[0]);
        } catch (InterruptedException ex) {
            throw new RuntimeException(ex);
        }
    }
}
