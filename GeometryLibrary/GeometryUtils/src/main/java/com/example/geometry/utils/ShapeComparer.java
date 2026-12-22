package com.example.geometry.utils;

import com.example.geometry.core.Shape;

public final class ShapeComparer {
    private ShapeComparer() {}

    public static int compareByArea(Shape a, Shape b) {
        return Double.compare(a.area(), b.area());
    }

    public static int compareByPerimeter(Shape a, Shape b) {
        return Double.compare(a.perimeter(), b.perimeter());
    }

    public static boolean sameArea(Shape a, Shape b, double eps) {
        return Math.abs(a.area() - b.area()) < eps;
    }
}