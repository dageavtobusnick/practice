package com.example.geometry.shapes3d;

public class Cube implements Shape3D {
    private final double side;

    public Cube(double side) {
        if (side <= 0)
            throw new IllegalArgumentException("side must be > 0");
        this.side = side;
    }

    @Override public double volume() {
        return side * side * side;
    }
    @Override public double surfaceArea() {
        return 6 * side * side;
    }
    @Override public String name() {
        return "Cube(a=" + side + ")";
    }
}