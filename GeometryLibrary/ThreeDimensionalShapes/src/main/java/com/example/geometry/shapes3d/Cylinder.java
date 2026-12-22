package com.example.geometry.shapes3d;

public class Cylinder implements Shape3D {
    private final double radius, height;

    public Cylinder(double radius, double height) {
        if (radius <= 0 || height <= 0)
            throw new IllegalArgumentException("radius and height must be > 0");
        this.radius = radius;
        this.height = height;
    }

    @Override public double volume() {
        return Math.PI * radius * radius * height;
    }

    @Override public double surfaceArea() {
        return 2 * Math.PI * radius * (radius + height);
    }

    @Override public String name() {
        return "Cylinder(r=" + radius + ",h=" + height + ")";
    }
}
