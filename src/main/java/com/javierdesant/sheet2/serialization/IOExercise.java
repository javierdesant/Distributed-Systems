package com.javierdesant.sheet2.serialization;

import com.javierdesant.Exercise;

public class IOExercise implements Exercise {
    public static void main(String[] args) {
        new Writer().run();
        new Reader().run();
    }

    @Override
    public void run() {
        IOExercise.main(new String[0]);
    }
}
