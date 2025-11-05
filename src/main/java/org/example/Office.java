package org.example;

public class Office {
    public static void main(String[] args) {
        try {
            System.out.println("=== Штатный работник (валидные данные) ===");
            RegularWorker rw = new RegularWorker("Парси Артем", "Инженер-программист", 1500, 200);
            System.out.println("Зарплата: " + rw.calculateSalary());

            System.out.println("\n=== Невалидное ФИО (ожидаем Worker.FullNameException) ===");
            try {
                new RegularWorker("   ", "Менеджер", 1200, 100);

            } catch (Worker.FullNameException e) {
                System.out.println("OK: " + e.getMessage());
            }


            System.out.println("\n=== Отрицательная премия (ловим в calculateSalary) ===");
            RegularWorker badBonus = new RegularWorker("Карпач Алексей", "Менеджер", 1800, -100);
            System.out.println("Зарплата: " + badBonus.calculateSalary());

            System.out.println("\n=== Контрактный работник (валидные данные) ===");
            ContractWorker cw = new ContractWorker("Примшиц Алексей", "Дизайнер", 2500);
            System.out.println("Зарплата: " + cw.calculateSalary());

            System.out.println("\n=== Отрицательный оклад (ожидаем Worker.SalaryException) ===");
            try {
                new ContractWorker("Губин Михаил", "Программист", -1000);
            } catch (Worker.SalaryException e) {
                System.out.println("OK: " + e.getMessage());
            }


            System.out.println("\n=== CompanyUnit / Division проверки ===");
            CompanyUnit cu = new CompanyUnit("  Clean Motors Intl.  ");
            cu.setName(" ");
            Division it = new Division("IT-отдел", 10);
            it.setWorkersCount(12);
            System.out.println("Компания: " + cu.getName() + ", отдел: " + it.getName() + ", сотрудников: " + it.getWorkersCount());

        } catch (Exception e) {
            System.out.println("Критическая ошибка: " + e.getMessage());
        }
    }
}

