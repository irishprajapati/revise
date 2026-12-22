package hash_equals;

public class EmployeeData {

    void main() {
        Employee e = new Employee("Finance", 101, "Sita Rai", 85000);

        System.out.println(e);
        System.out.println("Created: " + e);
        System.out.println("Salary visible in log? " + e.toString().contains("85000"));
    }

}

class Employee {

    private final int id;
    private final String name;
    private final String department;
    private final double salary;

    public Employee(String department, int id, String name, double salary) {
        this.department = department;
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "Employee[id=" + id + ", Name=" + name + ", Department= " + department;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null)

    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

}
