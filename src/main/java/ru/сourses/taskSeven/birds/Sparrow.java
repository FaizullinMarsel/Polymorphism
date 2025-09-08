package ru.сourses.taskSeven.birds;

public class Sparrow extends Birds {
    private final String SOUND_SPARROW = "чырык";
    @Override
    public void Sing() {
        System.out.println(SOUND_SPARROW);
    }
}
