package ru.сourses.packages.taskThree;

import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Mathematics {

    public int raisingPower(String x, String y){
        return (int) pow(parseInt(x),parseInt(y));
    }
}
