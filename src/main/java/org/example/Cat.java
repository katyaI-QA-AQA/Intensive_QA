package org.example;

public class Cat extends Animal {
    static int catCount = 0;
    int appetite;
    boolean isFull = false;

    public Cat(String name, int appetite) {
        super(name);
        this.appetite = appetite;
        catCount++;
    }

    @Override
    public void run(int length) {
        if (length <= 200) System.out.println(name + " пробежал " + length + " м.");
        else System.out.println(name + " не может столько бежать.");
    }

    @Override
    public void swim(int length) {
        System.out.println(name + " не умеет плавать!");
    }

    public void eat(Plate plate) {
        if (plate.decreaseFood(this.appetite)) {
            this.isFull = true;
            System.out.println(name + " поел.");
        } else {
            System.out.println(name + " не поел, мало еды!");
        }
    }
}
