package ru.сourses.taskSeven;

import java.util.Random;

public class RandomValues {

    public static int getRandomSoundCuckoo(){

        return new Random().nextInt(1,11);
    }
    public static int getRandomSoundParrot(){
        return new Random().nextInt(3)+1;
    }
}
