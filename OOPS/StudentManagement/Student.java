package OOPS.StudentManagement;

public class Student extends Person {

    private int studentId;
    private String course;
    private double marks;

    public Student(String name, int age, int studentId, String course, double marks) {
        super(name, age);
        this.studentId = studentId;
        this.course = course;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getCourse() {
        return course;
    }

    public double getMarks() {
        return marks;
    }

    public void displayStudentDetails() {
        System.out.println("Name: " + getName() + "Age: " + getAge() + "StudentId: " + studentId + "Course: " + course + " Marks: " + getMarks()
        );
    }
}
