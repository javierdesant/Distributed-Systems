package com.javierdesant.sheet2.serialization;

import com.javierdesant.sheet2.displays.Display;
import com.javierdesant.sheet2.displays.DisplayerExercise;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Writer implements Runnable {
    public static final String OUTPUT_DIR = "out";
    public static final String OUTPUT_FILE = "display.ser";

    public static void main(String[] args) {
        File outDir = new File(OUTPUT_DIR);

        createOutDir(outDir);

        Display[] array = DisplayerExercise.getDisplayArray();

        try {
            System.out.println("Writing to file " + OUTPUT_FILE + " in " + OUTPUT_DIR + "...");
            FileOutputStream fs = new FileOutputStream(OUTPUT_DIR + "/" + OUTPUT_FILE);
            ObjectOutputStream os = new ObjectOutputStream(fs);
            os.writeObject(array);
            os.close();
        } catch (IOException ex) {
            System.err.println("Error writing the file " + OUTPUT_FILE + " in " + OUTPUT_DIR + ": " + ex);
        }
    }

    private static void createOutDir(File outDir) {
        if (!outDir.exists()) {
            if (!outDir.mkdirs()) {
                System.err.println("Error creating output directory");
            }
        }
    }

    @Override
    public void run() {
        Writer.main(new String[0]);
    }
}