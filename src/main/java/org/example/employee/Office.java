package org.example.employee;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Office {
    public static void main(String[] args) {
        List<Emploeyy> employees = new ArrayList<>();
        employees.add(new FixedSalaryEmployee("Парис А.В.", 5000));
        employees.add(new FixedSalaryEmployee("Примшиц А.Г.", 4200));
        employees.add(new FixedSalaryEmployee("Карпач А.Ю.", 6000));
        employees.add(new FixedSalaryEmployee("Иванова Н.А.", 6000));

        employees.add(new HourlyEmployee("Смирнов В.В.", 25));
        employees.add(new HourlyEmployee("Павлюченко Д.Д.", 18.5));
        employees.add(new HourlyEmployee("Александров С.С.", 30));


        Collections.sort(employees);



        System.out.println("ID  Имя                  Среднемес. зарплата");
        System.out.println("--------------------------------------------");
        for (Emploeyy e : employees) {
            System.out.printf("%-3d %-20s %10.2f%n", e.getId(), e.getName(), e.averageMonthlySalary());
        }

        System.out.println("\nПервые 5 имён из отсортированного списка:");
        for (int i = 0; i < Math.min(5, employees.size()); i++) {
            System.out.println(employees.get(i).getName());
        }

        System.out.println("\nПоследние 3 идентификатора из отсортированного списка:");
        int n = employees.size();
        int start = Math.max(0, n - 3);
        for (int i = start; i < n; i++) {
            System.out.println(employees.get(i).getId());
        }
    }
}
