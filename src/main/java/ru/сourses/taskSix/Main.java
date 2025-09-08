package ru.сourses.taskSix;

import ru.сourses.taskFive.Fraction;

public class Main {
    public static void main(String[] args) {
        Fraction fraction = new Fraction(3,5);
        Addition addition = new Addition();
        Number [] value = {2, fraction, 2.3};
        System.out.println(addition.sumAll(value));
    }
}
