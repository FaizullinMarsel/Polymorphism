package ru.сourses.taskNine.geometry;

import ru.сourses.taskNine.Line;
import ru.сourses.taskNine.Point;

public class Square implements GeometricFigure {
    Point point;
    Line line;

    public Square(Point point, Line line) {
        this.point = point;
        this.line = line;
    }

    @Override
    public double getArea() {
        return line.length()* line.length();
    }
}
