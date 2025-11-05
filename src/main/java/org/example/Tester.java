package org.example;


public class Tester {
    private String name;
    private String surname;
    private int experienceInYears;
    private String englishLevel;
    private double salary;

    public Tester(String name, String surname) {
        this(name, surname, 0, "C2", 0.0);
    }

    public Tester(String name, String surname, int experienceInYears) {
        this(name, surname, experienceInYears, "B2", 123.0);
    }

    public Tester(String name, String surname, int experienceInYears, String englishLevel, double salary) {
        this.name = name;
        this.surname = surname;
        this.experienceInYears = experienceInYears;
        this.englishLevel = englishLevel;
        this.salary = salary;
    }

    public void work() {
        System.out.println(full() + " Тест");
    }

    public void work(int hours, boolean remote) {
        System.out.println(full() + " работает " + hours + " удалено=" + remote);
    }
    public void work(String project) {
        System.out.println(full() + " тест проекта: " + project);
    }

    public static double maxSalary(Tester... testers) {
        if (testers == null || testers.length == 0) return 0.0;
        double max = testers[0].salary;
        for (Tester t : testers) {
            if (t.salary > max) {
                max = t.salary;
            }
        }
        return max;
    }

    private String full() {
        return name + " " + surname + " (" + englishLevel + ", " + experienceInYears + ")";
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}


