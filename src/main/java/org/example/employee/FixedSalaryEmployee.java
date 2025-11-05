package org.example.employee;

public class FixedSalaryEmployee extends Emploeyy {
    private final double monthlySalary;

    public FixedSalaryEmployee(String name, double monthlySalary) {
        super(name);
        this.monthlySalary = monthlySalary;
    }

    @Override
    public double averageMonthlySalary() {
        return monthlySalary;
    }
}
