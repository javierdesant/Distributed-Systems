package com.javierdesant.sheet1.threads;

public class MyThread extends Thread {
    private final int id;

    public MyThread(int id) {
        this.id = id;
    }

    public void run() {
        for (int i = 0; i < 5; i++) {
            System.out.println(id + " - " + Thread.currentThread().getName());

            if ((i + 1) % 2 == 0) {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException ex) {
                    System.err.println("Thread " + id + " interrupted");
                }
            }
        }
    }
}
