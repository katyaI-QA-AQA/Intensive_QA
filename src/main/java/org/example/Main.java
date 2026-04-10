package org.example;

    public class Main {
        public static void main(String[] args) {

            Product[] productsArray = new Product[5];
            productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung", "Korea", 5599, true);
            productsArray[1] = new Product("iPhone 16 Pro", "10.09.2024", "Apple", "USA", 4500, false);
            productsArray[2] = new Product("Xiaomi 14", "15.12.2024", "Xiaomi", "China", 2800, false);
            productsArray[3] = new Product("Pixel 9", "20.08.2024", "Google", "USA", 3200, true);
            productsArray[4] = new Product("Sony Xperia 1", "05.01.2025", "Sony", "Japan", 4000, false);

            for (Product p : productsArray) {
                p.displayInfo();
            }
            Park centralPark = new Park();


            Park.Attraction rollerCoaster = centralPark.new Attraction("Американские горки", "10:00-22:00", 25);
            Park.Attraction carousel = centralPark.new Attraction("Карусель Ракушки", "09:00-21:00", 10);
            Park.Attraction bench = centralPark.new Attraction("Скамейка", "10:00-22:00", 7);

            rollerCoaster.printInfo();
            carousel.printInfo();
            bench.printInfo();
        }
    }

