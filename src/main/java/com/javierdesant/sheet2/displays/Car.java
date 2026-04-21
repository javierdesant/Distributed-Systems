package com.javierdesant.sheet2.displays;

public class Car implements Display {
    public String colour;
    public int horsepower;
    public float weight;

    public Car(String colour, int horsepower, float weight) {
        this.colour = colour.toLowerCase();
        this.horsepower = horsepower;
        this.weight = weight;
    }

    public void print() {
        System.out.printf("colour: %s%n horsepower: %d%n weight: %f", colour, horsepower, weight);
    }
}
