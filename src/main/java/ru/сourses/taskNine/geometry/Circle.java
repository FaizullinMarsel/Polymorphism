package ru.сourses.taskNine.geometry;

import ru.сourses.taskNine.Point;

public class Circle implements GeometricFigure {
    double radius;
    Point point;

    public Circle(double radius, Point point) {
        this.radius = radius;
        this.point = point;
    }

    @Override
    public double getArea() {
        return Math.PI*radius*radius;
    }
}
