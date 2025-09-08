package ru.сourses.taskThree.lines;

import ru.сourses.taskThree.Point;

public class ClosedPolyPolyLine extends PolyLine implements Measurable{

    public ClosedPolyPolyLine(Point[] points) {
        super(points);
    }

    @Override
    public double getLength() {
        double sum = super.getLength();
        double len3, len4;
        len3 = points[0].x - points[points.length - 1].x;
        len4 = points[0].y - points[points.length - 1].y;
        sum += Math.sqrt(len3 * len3 + len4 * len4);
        return sum;
    }
}
