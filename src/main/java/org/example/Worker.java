package org.example;

public abstract class Worker {
    private String fullName;
    private String position;
    private double baseSalary;

    public static class FullNameException extends Exception {
        public FullNameException(String msg) { super(msg); }
    }

    public static class PositionException extends Exception {
        public PositionException(String msg) { super(msg); }
    }

    public static class SalaryException extends Exception {
        private final double salaryValue;
        public SalaryException(double value) {
            super("Невозможно создать работника – указан отрицательный оклад: " + value);
            this.salaryValue = value;
        }
        public double getSalaryValue() { return salaryValue; }
    }

    public static class NumberFormatExceptionExt extends Exception {
        public NumberFormatExceptionExt(String msg) { super(msg); }
    }

    public Worker(String fullName, String position, double baseSalary)
            throws FullNameException, PositionException, SalaryException, NumberFormatExceptionExt {
        this.fullName = validateFullName(fullName);
        this.position = validatePosition(position);
        this.baseSalary = validateSalary(baseSalary);
    }

    public String getFullName() { return fullName; }

    public void setFullName(String fullName) throws FullNameException {
        this.fullName = validateFullName(fullName);
    }

    public String getPosition() { return position; }

    public void setPosition(String position) throws PositionException {
        this.position = validatePosition(position);
    }

    public double getBaseSalary() { return baseSalary; }

    public void setBaseSalary(double baseSalary)
            throws SalaryException, NumberFormatExceptionExt {
        this.baseSalary = validateSalary(baseSalary);
    }

    public abstract double calculateSalary();

    private static String validateFullName(String value) throws FullNameException {
        if (value == null) throw new FullNameException("ФИО не может быть null.");
        String v = value.trim();
        if (v.isEmpty()) throw new FullNameException("ФИО не может быть пустым.");
        if (v.length() > 120) throw new FullNameException("ФИО слишком длинное (>120 символов).");
        if (!v.matches("^[А-Яа-яA-Za-z\\s\\-']+$"))
            throw new FullNameException("ФИО содержит недопустимые символы.");
        return v;
    }

    private static String validatePosition(String value) throws PositionException {
        if (value == null) throw new PositionException("Должность не может быть null.");
        String v = value.trim();
        if (v.isEmpty()) throw new PositionException("Должность не может быть пустой.");
        if (v.length() > 80) throw new PositionException("Должность слишком длинная (>80 символов).");
        if (v.matches(".*\\d.*"))
            throw new PositionException("Должность не может содержать цифры.");
        if (!v.matches("^[А-Яа-яA-Za-z\\s\\-]+$"))
            throw new PositionException("Должность содержит недопустимые символы.");
        return v;
    }

    private static double validateSalary(double value)
            throws SalaryException, NumberFormatExceptionExt {
        if (Double.isNaN(value) || Double.isInfinite(value))
            throw new NumberFormatExceptionExt("Оклад должен быть конечным числом.");
        if (value < 0) throw new SalaryException(value);
        return value;
    }
}
