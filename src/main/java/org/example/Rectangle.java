package org.example;

public class Rectangle implements Shape {
    private double a;
    private double b;
    private String fill;
    private String border;

    public Rectangle(double a, double b, String fill, String border) {
        this.a = a;
        this.b = b;
        this.fill = fill;
        this.border = border;
    }

    @Override public double getArea() { return a * b; }
    @Override public double getPerimeter() { return 2 * (a + b); }
    @Override public String getFillColor() { return fill; }
    @Override public String getBorderColor() { return border; }
}
