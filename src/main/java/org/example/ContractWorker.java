package org.example;

public class ContractWorker extends Worker {
    public ContractWorker(String fullName, String position, double baseSalary)
            throws FullNameException, PositionException, SalaryException, NumberFormatExceptionExt {
        super(fullName, position, baseSalary);
    }

    @Override
    public double calculateSalary() {
        try {
            return getBaseSalary();
        } catch (Exception e) {
            System.out.println("Ошибка при расчёте зарплаты контрактного работника: " + e.getMessage());
            return 0;
        }
    }
}
