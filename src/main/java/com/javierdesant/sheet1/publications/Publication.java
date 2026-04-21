package com.javierdesant.sheet1.publications;

import com.javierdesant.sheet2.displays.Display;

public class Publication implements Printable, Display {
    private final String title;
    private final String language;
    private final float price;

    public Publication(String title, String language, float price) {
        this.title = title;
        this.language = language;
        this.price = price;
    }

    public void print() {
        System.out.print(this);
    }

    @Override
    public String toString() {
        return String.format("%s (%s) $%.2f", title, language, price);
    }
}
