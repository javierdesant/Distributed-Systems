package com.javierdesant.sheet2.serialization;

import com.javierdesant.sheet2.displays.Display;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.Arrays;

public class Reader implements Runnable {

    public static void main(String[] args) {
        try {
            System.out.println("Reading from file " + Writer.OUTPUT_FILE + " in " + Writer.OUTPUT_DIR + "...");
            FileInputStream fs = new FileInputStream(Writer.OUTPUT_DIR + "/" + Writer.OUTPUT_FILE);
            ObjectInputStream is = new ObjectInputStream(fs);
            Display[] array = (Display[]) is.readObject();
            System.out.println(Arrays.toString(array));
            System.out.println("Read " + array.length + " objects");
            for (Display d : array) {
                d.print();
                System.out.println();
            }
            is.close();
        } catch (ClassNotFoundException | IOException ex) {
            System.err.println(ex);
        }
    }

    @Override
    public void run() {
        Reader.main(new String[0]);
    }
}
