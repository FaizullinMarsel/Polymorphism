package ru.сourses.taskOneAndTwo;

public class Main {
    public static void main(String[] args) {
        Point pointOne = new Point(1,1);
        Point pointTwo = new Point( 2,4);
        Point pointThree = new Point(5,1);
        Point pointFour = new Point(3,1);
        Point[] arr = {pointOne, pointTwo, pointThree, pointFour};
        ClosedPolyLine closedPolyLine = new ClosedPolyLine(arr);
        System.out.println(closedPolyLine.length());
    }
}
