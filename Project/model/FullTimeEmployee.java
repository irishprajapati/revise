package Project.model;

public class FullTimeEmployee extends Employee {

    private final double monthlySalary;

    public FullTimeEmployee(String name, double monthlySalary) {
        super(name);
        if (monthlySalary <= 0) {
            throw new IllegalArgumentException("Salary must not be negative");
        }
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double calculateMonthlyPay() {
        return monthlySalary;
    }

    @Override
    public String getRole() {
        return "FullTimeEmployee";
    }
}
