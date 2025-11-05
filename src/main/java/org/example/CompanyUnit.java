package org.example;

public class CompanyUnit {
    private String name;

    public static class NameException extends Exception {
        public NameException(String msg) { super(msg); }
    }

    public CompanyUnit(String name) throws NameException {
        this.name = validateName(name);
    }

    public String getName() { return name; }

    public void setName(String name) throws NameException {
        this.name = validateName(name);
    }

    private static String validateName(String value) throws NameException {
        if (value == null) throw new NameException("Название компании не может быть null.");
        String v = value.trim();
        if (v.isEmpty()) throw new NameException("Название компании не может быть пустым.");
        if (v.length() > 100) throw new NameException("Название компании слишком длинное (>100 символов).");
        return v;
    }
}
