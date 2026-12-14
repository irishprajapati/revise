package Project.model;

public class Employee {

    private static int nextId = 1001;
    private final int id;
    private final String name;

    public Employee(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be empty");
        }
        this.id = nextId;
        this.name = name;

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double calculateMonthlyPay() {
        return 0;
    }

    public String getRole() {
        return "Full-time";
    }

    @Override
    public String toString() {
        return "[" + id + "] " + name + " (" + getRole() + ")";
    }
}
