package ru.сourses.taskOneAndTwo;

public class ClosedPolyLine extends PolyLine{
    public ClosedPolyLine(Point[] points) {
        super(points);
    }
    @Override
    public double length(){
        double sum = super.length();
        double len3, len4;
        len3 = points[0].x - points[points.length - 1].x;
        len4 = points[0].y - points[points.length - 1].y;
        sum += Math.sqrt(len3 * len3 + len4 * len4);
        return sum;
    }
}
