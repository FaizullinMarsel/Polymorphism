package ru.сourses.taskThree;

import ru.сourses.taskThree.lines.Measurable;

public class Utils {
    public double totalLength(Measurable[] objects){
        double totalSum = 0;
        for (Measurable object : objects){
            totalSum += object.getLength();
        }
        return totalSum;
    }
}
