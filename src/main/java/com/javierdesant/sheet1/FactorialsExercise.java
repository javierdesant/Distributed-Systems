package com.javierdesant.sheet1;

import com.javierdesant.Exercise;

import java.math.BigInteger;
import java.util.InputMismatchException;
import java.util.Scanner;

public class FactorialsExercise implements Exercise {
    @Override
    public void run() {
        FactorialsExercise.main(new String[0]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int i = -1;

        System.out.println("Type a number to calculate its factorial:");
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

        System.out.println("Factorial of " + i + " is " + calcFactorial(BigInteger.valueOf(i)));
    }

    private static BigInteger calcFactorial(BigInteger i) {
        if (i.compareTo(BigInteger.ZERO) < 0) {
            throw new IllegalArgumentException("i must be positive");
        }

        if (i.compareTo(BigInteger.ZERO) == 0) {
            return BigInteger.ONE;
        } else {
            return i.multiply(calcFactorial(i.subtract(BigInteger.ONE)));
        }
    }
}
