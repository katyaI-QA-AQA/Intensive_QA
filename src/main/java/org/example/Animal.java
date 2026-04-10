package org.example;

public abstract class Animal {
    String name;
    static int animalCount = 0;

    public Animal(String name) {
        this.name = name;
        animalCount++;
    }

    public abstract void run(int length);
    public abstract void swim(int length);
}