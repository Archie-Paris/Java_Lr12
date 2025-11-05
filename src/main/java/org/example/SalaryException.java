package org.example;

public class SalaryException extends Exception {
    private double salaryValue;

    public SalaryException(double salaryValue) {
        super("Невозможно создать работника – указан отрицательный оклад: " + salaryValue);
        this.salaryValue = salaryValue;
    }

    public double getSalaryValue() {
        return salaryValue;
    }

}
