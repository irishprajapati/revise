package OOPS.Inheritance;

import OOPS.student;

public class Student extends Person {

    private String course;
    private static int nextRollno = 1;
    private int rollNo;

    public Student(String name, int age, String course) {
        // super(name, age);
        this.rollNo = nextRollno;
        nextRollno++;
        this.course = course;

    }

    public void study() {
        System.out.println(getName() + " is studying " + course);
    }

    public void showRoll() {
        System.out.println(rollNo);
    }
}
