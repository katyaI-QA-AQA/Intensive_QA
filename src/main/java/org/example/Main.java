package org.example;

public class Main {
    public static void main(String[] args) {
        Cat catKrosh = new Cat("Крош", 10);
        Dog dogArchick = new Dog("Арчик");
        Dog dogMery = new Dog("Мэри");

        catKrosh.run(200);
        catKrosh.run(201);

        dogArchick.run(501);
        dogMery.run(450);

        catKrosh.swim(7);
        dogMery.swim(10);

        System.out.println("Всего собак создано: " + Dog.dogCount);
        System.out.println("Всего котов создано: " + Cat.catCount);
        System.out.println("Всего животных: " + Animal.animalCount);

        Plate plate = new Plate(40);
        System.out.println("\n--- Начинаем кормление! ---");
        plate.info();

        Cat[] cats = {
                new Cat("Мурзик", 10),
                new Cat("Васька", 40),
                new Cat("Рыжик", 15),
                new Cat("Снежок", 5),
                catKrosh
        };

        for (Cat cat : cats) {
            cat.eat(plate);
        }

        System.out.println("\n--- Результаты обеда ---");
        for (Cat cat : cats) {
            System.out.println("Кот " + cat.name + " сыт? " + cat.isFull);
        }

        plate.addFood(20);
        plate.info();


        System.out.println("\n--- ГЕОМЕТРИЧЕСКИЕ ФИГУРЫ ---");

        Shape circle = new Circle(5, "Красный", "Черный");
        Shape rect = new Rectangle(10, 20, "Синий", "Белый");
        Shape tri = new Triangle(3, 4, 5, "Зеленый", "Желтый");

        circle.printInfo();
        rect.printInfo();
        tri.printInfo();
    }
}
