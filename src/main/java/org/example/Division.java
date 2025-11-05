package org.example;

public class Division {
    private String name;
    private int workersCount;

    public static class NameException extends Exception {
        public NameException(String msg) { super(msg); }
    }
    public static class WorkersCountException extends Exception {
        public WorkersCountException(String msg) { super(msg); }
    }

    public Division(String name, int workersCount) throws NameException, WorkersCountException {
        this.name = validateName(name);
        this.workersCount = validateWorkersCount(workersCount);
    }

    public String getName() { return name; }
    public void setName(String name) throws NameException {
        this.name = validateName(name);
    }

    public int getWorkersCount() { return workersCount; }
    public void setWorkersCount(int workersCount) throws WorkersCountException {
        this.workersCount = validateWorkersCount(workersCount);
    }

    private static String validateName(String value) throws NameException {
        if (value == null) throw new NameException("Название отдела не может быть null.");
        String v = value.trim();
        if (v.isEmpty()) throw new NameException("Название отдела не может быть пустым.");
        if (v.length() > 100) throw new NameException("Название отдела слишком длинное (>100 символов).");
        return v;
    }

    private static int validateWorkersCount(int value) throws WorkersCountException {
        if (value < 0) throw new WorkersCountException("Количество сотрудников не может быть отрицательным.");
        return value;
    }
}
