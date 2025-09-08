package ru.сourses.taskFive;

public class Main {
    public static void main(String[] args) {
        Fraction fraction = new Fraction(1000000000,3);
        System.out.println(fraction);
        System.out.println(fraction.doubleValue());
        System.out.println(fraction.intValue());
        System.out.println(fraction.floatValue());
        System.out.println(fraction.longValue());
    }
}
