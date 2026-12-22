package com.example.geometry.core;

public class Triangle implements Shape {
    private final double a, b, c;

    public Triangle(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0)
            throw new IllegalArgumentException("sides must be > 0");
        if (a + b <= c || a + c <= b || b + c <= a)
            throw new IllegalArgumentException("triangle inequality violated");
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    public double area() {
        var s = perimeter() / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    public double perimeter() {

        return a + b + c;
    }

    @Override
    public String name() {

        return "Triangle(" + a + "," + b + "," + c + ")";
    }
}
