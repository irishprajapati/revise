package OOPS.StudentManagement;

public class Main {

    public static void main(String[] args) {
        Student student1 = new Student("Claude", 21, 1001, "BIT", 85.5);
        //student1.displayPersonalDetails();
        student1.displayStudentDetails();
        Student student2 = new Student("Nikhil", 22, 1002, "CSIT", 78);
        // student2.displayPersonalDetails();
        student2.displayStudentDetails();
    }
}
