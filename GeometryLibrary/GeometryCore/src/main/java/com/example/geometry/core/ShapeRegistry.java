package com.example.geometry.core;

import java.util.ArrayList;
import java.util.List;

public class ShapeRegistry {
    private final List<Shape> shapes = new ArrayList<>();

    public void register(Shape shape) {
        shapes.add(shape);
    }

    public List<Shape> all() {
        return shapes;
    }

    public double totalArea() {
        return shapes.stream().mapToDouble(Shape::area).sum();
    }
}
