package org.example.employee;

public class HourlyEmployee extends Emploeyy {
    private final double hourlyRate;
    private static final double WORKING_DAYS_PER_MONTH = 20.8;
    private static final double HOURS_PER_DAY = 8.0;

    public HourlyEmployee(String name, double hourlyRate) {
        super(name);
        this.hourlyRate = hourlyRate;
    }

    @Override
    public double averageMonthlySalary() {
        return hourlyRate * HOURS_PER_DAY * WORKING_DAYS_PER_MONTH;
    }
}
