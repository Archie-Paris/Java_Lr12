package org.example.employee;

public abstract class Emploeyy implements Comparable<Emploeyy> {
    private static int NEXT_ID = 1;

    private final int id;
    private final String name;

    protected Emploeyy(String name) {
        this.id = NEXT_ID++;
        this.name = name;
    }

    public int getId() { return id; }
    public String getName() { return name; }

    public abstract double averageMonthlySalary();

    @Override
    public int compareTo(Emploeyy other) {
        int cmp = Double.compare(this.averageMonthlySalary(), other.averageMonthlySalary());
        if (cmp != 0) return cmp;
        return this.name.compareToIgnoreCase(other.name);
    }

    @Override
    public String toString() {
        return String.format("%-3d %-20s %10.2f", id, name, averageMonthlySalary());
    }
}
