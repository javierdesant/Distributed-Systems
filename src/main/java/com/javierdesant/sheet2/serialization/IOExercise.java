package com.javierdesant.sheet2.serialization;

import com.javierdesant.Exercise;

public class IOExercise implements Exercise {
    @Override
    public void run() {
        IOExercise.main(new String[0]);
    }

    public static void main(String[] args) {
        new Writer().run();
        new Reader().run();
    }
}
