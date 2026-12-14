package Project.model;

public class ContractEmployee extends Employee {

    private final double hourlyRate;
    private final double hoursWorked;

    public ContractEmployee(String name, double hourlyRate, double hoursWorked) {
        super(name);
        if (hourlyRate <= 0 || hoursWorked < 0) {
            throw new IllegalArgumentException("Invalid hourly rate or hours worked");
        }
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    @Override
    public double calculateMonthlyPay() {
        return hourlyRate * hoursWorked;
    }

    @Override
    public String getRole() {
        return "Contract";
    }
}
