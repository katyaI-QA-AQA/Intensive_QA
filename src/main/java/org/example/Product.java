package org.example;

public class Product {
        private String title;
        private String productionDate;
        private String manufacturer;
        private String country;
        private int price;
        private boolean isBooked;

        public Product(String title, String productionDate, String manufacturer,
                String country, int price, boolean isBooked) {
            this.title = title;
            this.productionDate = productionDate;
            this.manufacturer = manufacturer;
            this.country = country;
            this.price = price;
            this.isBooked = isBooked;
        System.out.println("Hello and welcome!");
    }

    public void displayInfo() {
        System.out.println("Товар: " + title + ", Цена: " + price +
                ", Производитель: " + manufacturer + ", Страна: " + country +
                ", Дата: " + productionDate + ", Забронирован: " + isBooked);
    }
}
