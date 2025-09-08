package ru.сourses.taskSeven.birds;

import ru.сourses.taskSeven.RandomValues;

public class Cuckoo extends Birds{

    private final String SOUND_CUCKOO = "ку-ку";

    @Override
    public void Sing() {
        for (int i = 0; i < RandomValues.getRandomSoundCuckoo() ; i++)
            System.out.println(SOUND_CUCKOO);
    }
}
