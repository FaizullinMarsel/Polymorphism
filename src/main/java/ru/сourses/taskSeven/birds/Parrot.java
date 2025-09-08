package ru.сourses.taskSeven.birds;

import ru.сourses.taskSeven.RandomValues;

public class Parrot extends Birds {
    private String sound;

    public Parrot(String text) {
        this.sound = text;
    }

    @Override
    public void Sing() {
        System.out.println(sound.substring(0, RandomValues.getRandomSoundParrot()));
    }
}
