package OOPS.Inheritance;

public class Teacher extends Person {

    private String subject;
    private double salary;

    public Teacher(String name, int age, String subject, double salary) {
        super(name, age);
        this.subject = subject;
        this.salary = salary;
    }

    public void teach() {
        System.out.println(getName() + "teaches " + subject);
    }

    public void giveRaise(double percent) {
        salary = salary + (salary * percent / 100);
        System.out.println("Raised salary is: " + salary);
    }
}
