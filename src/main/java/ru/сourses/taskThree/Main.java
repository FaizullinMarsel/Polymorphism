package ru.сourses.taskThree;

import ru.сourses.taskThree.lines.ClosedPolyPolyLine;
import ru.сourses.taskThree.lines.Measurable;

public class Main {
    public static void main(String[] args) {

        Utils utils = new Utils();
        // создаю объекты типа ObjectString и вызываю метод подсчета символов
        ObjectString objectStringOne = new ObjectString("текст");
        double one = objectStringOne.getLength();
        ObjectString objectStringTwo = new ObjectString("тест");
        double two = objectStringTwo.getLength();

        Point pointOne = new Point(1,1);
        Point pointTwo = new Point( 2,4);
        Point pointThree = new Point(5,1);
        Point pointFour = new Point(3,1);
        //добавляю подсчитанные символы в 5 точку линии
        Point pointFive = new Point((int) one, (int) two);

        Point [] arrTwo = {pointOne,pointTwo,pointThree,pointFour,pointFive};
        ClosedPolyPolyLine closedPolyLine = new ClosedPolyPolyLine(arrTwo);
        Measurable[] measurables = {closedPolyLine};
        System.out.println(utils.totalLength(measurables));
    }
}
