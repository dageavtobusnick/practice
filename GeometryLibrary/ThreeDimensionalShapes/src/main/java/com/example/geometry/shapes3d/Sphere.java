package com.example.geometry.shapes3d;

public class Sphere implements Shape3D {
    private final double radius;

    public Sphere(double radius) {
        if (radius <= 0)
            throw new IllegalArgumentException("radius must be > 0");
        this.radius = radius;
    }

    @Override public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override public double surfaceArea() {
        return 4 * Math.PI * radius * radius;
    }

    @Override public String name() {
        return "Sphere(r=" + radius + ")";
    }
}
