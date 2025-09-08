package ru.сourses.taskSeven;

import ru.сourses.taskSeven.birds.Birds;
import ru.сourses.taskSeven.birds.Cuckoo;
import ru.сourses.taskSeven.birds.Parrot;
import ru.сourses.taskSeven.birds.Sparrow;

public class Main {
    public static void main(String[] args) {
        Cuckoo cuckoo = new Cuckoo();
        Sparrow sparrow = new Sparrow();
        Parrot parrot = new Parrot("Робинзон Крузо");
        Birds[] birds = {cuckoo,sparrow,parrot};
        soundsBirds(birds);
    }
    public static void soundsBirds(Birds [] birds){
        for (Birds bird: birds){
            bird.Sing();
        }
    }
}
