package org.example;

public class Park {
    String parkName;

    public class Attraction {
        String name;
        String workingHours;
        int cost;

        public Attraction(String name, String workingHours, int cost) {
            this.name = name;
            this.workingHours = workingHours;
            this.cost = cost;
        }

        public void printInfo() {
            System.out.println("Аттракцион: " + name + " | Работает: " + workingHours + " | Цена: " + cost);
        }
    }
}
