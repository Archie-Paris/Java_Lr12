package org.example;

public class RegularWorker extends Worker {
    private double bonus;

    public static class BonusFormatException extends Exception {
        public BonusFormatException(String msg) { super(msg); }
    }
    public static class BonusException extends Exception {
        public BonusException(String msg) { super(msg); }
    }

    public RegularWorker(String fullName, String position, double baseSalary, double bonus)
            throws FullNameException, PositionException, SalaryException, NumberFormatExceptionExt, BonusFormatException {
        super(fullName, position, baseSalary);
        this.bonus = validateBonusNumber(bonus);
    }

    public double getBonus() { return bonus; }
    public void setBonus(double bonus) throws BonusFormatException {
        this.bonus = validateBonusNumber(bonus);
    }

    @Override
    public double calculateSalary() {
        try {
            if (bonus < 0) throw new BonusException("Ошибка: премия не может быть отрицательной!");
            return getBaseSalary() + bonus;
        } catch (BonusException e) {
            System.out.println(e.getMessage());
            return getBaseSalary();
        } catch (Exception e) {
            System.out.println("Неожиданная ошибка при расчёте зарплаты: " + e.getMessage());
            return 0;
        }
    }

    private static double validateBonusNumber(double value) throws BonusFormatException {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            throw new BonusFormatException("Премия должна быть конечным числом.");
        }
        return value;
    }
}

