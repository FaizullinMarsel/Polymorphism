package ru.сourses.taskThree;

import ru.сourses.taskThree.lines.Measurable;

public class ObjectString implements Measurable {
    String text;

    public ObjectString(String text) {
        this.text = text;
    }

    @Override
    public double getLength() {
        return text.length();
    }
}
