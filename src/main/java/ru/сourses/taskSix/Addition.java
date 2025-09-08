package ru.сourses.taskSix;

public class Addition {

    public double sumAll(Number [] numbers){
        double sum = 0;
        for ( Number number: numbers){
            sum += number.doubleValue();
        }
        return sum;
    }
}
