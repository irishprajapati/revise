package OOPS.EmployeeData;

public class Employee {

    //instance variable
    private int empId;
    private String name;
    private double salary;

    //static variable
    private static String companyName = "Leapfrog Private Limited";
    private static int employeeCount = 0;
    private static int nextEmpId = 1001;

    //argument constructor
    public Employee(String name, double salary) {
        this.empId = nextEmpId;
        nextEmpId++;
        this.name = name;
        if (salary < 0) {
            this.salary = 0;
        } else {
            this.salary = salary;
        }
    }

    //no args constructor with default salary of 20k
    public Employee() {
        this("Unknown", 20000);
    }

    //display method
    public void display() {
        System.out.println("Id: " + empId + " | Name: " + name
                + " | Salary: " + salary + " | Company: " + companyName);
    }

    public static int getEmployeeCount() {
        return employeeCount++;
    }

    public void giveRaise(double percent) {
        salary = salary + (salary * percent / 100);
    }

    public static Employee getHighestPaid(Employee a, Employee b) {
        if (a.salary > b.salary) {
            return a;
        } else {
            return b;
        }
    }
}
