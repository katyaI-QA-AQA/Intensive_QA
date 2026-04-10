package org.example;

public class Dog extends Animal {
    static int dogCount = 0;

    public Dog(String name) {
        super(name);
        dogCount++;
    }

    @Override
    public void run(int length) {
        if (length <= 500) System.out.println(name + " пробежал(а) " + length + " м.");
        else System.out.println(name + " не может столько бежать.");
    }

    @Override
    public void swim(int length) {
        if (length <= 10) System.out.println(name + " проплыл(а) " + length + " м.");
        else System.out.println(name + " не может столько плыть.");
    }
}
