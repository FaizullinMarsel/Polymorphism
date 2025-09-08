package ru.сourses.taskNine.geometry;

import ru.сourses.taskNine.Line;
import ru.сourses.taskNine.Point;

public class Rectangle implements GeometricFigure {
    Point point;
    Line lineOne;
    Line lineTwo;

    public Rectangle(Point point, Line lineOne, Line lineTwo) {
        this.point = point;
        this.lineOne = lineOne;
        this.lineTwo = lineTwo;
    }

    @Override
    public double getArea() {
        return lineOne.length() * lineTwo.length();
    }
}
