package ru.сourses.taskNine;

import ru.сourses.taskNine.geometry.Circle;
import ru.сourses.taskNine.geometry.Square;

public class Main {
    public static void main(String[] args) {
        Point pointOne = new Point(1,5);
        //Круг
        Circle circle = new Circle(2, pointOne);
        System.out.println(circle.getArea());
        //Квадрат
        Point pointTwo = new Point(5,5);
        Point[] arrSquare = {pointOne,pointTwo};
        Line lineOne = new Line(arrSquare);
        Square square = new Square(pointOne,lineOne);
        System.out.println(square.getArea());
    }

}
