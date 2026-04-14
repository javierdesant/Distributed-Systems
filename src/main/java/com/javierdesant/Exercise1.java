package com.javierdesant;

import java.util.InputMismatchException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Exercise1 implements Exercise {
    @Override
    public void run() {
        Exercise1.main(new String[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = -1;

        System.out.println("Type a number:");
        do {
            try {
                System.out.print(" > ");
                i = sc.nextInt();
                if (i < 0) {
                    System.out.println("Negative numbers are not allowed");
                }
            } catch (InputMismatchException ex) {
                System.out.println("Type a number");
            }
        } while (i < 0);

        System.out.println("Factorial of " + i + " is " + calcFactorial(i));


    }

    private static int calcFactorial(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("i must be positive");
        }

        if (i == 0) {
            return 1;
        } else {
            return i * calcFactorial(i - 1);
        }
    }
}
