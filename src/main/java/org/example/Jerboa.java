package org.example;

public class Jerboa {
    private String name;
    private int age;
    public double speed;

    public Jerboa(String name, int age, double speed) {
        this.name = name;
        this.age = age;
        this.speed = speed;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }

    public void jump() {
        System.out.println(name + " прыгает со скоростью " + speed + " м/с!");
    }

    public void showInfo() {
        System.out.println("Имя: " + name);
        System.out.println("Возраст: " + age);
        System.out.println("Скорость: " + speed);
    }

    public static void main(String[] args) {
        Jerboa j1 = new Jerboa("Григорий", 3, 5.2);
        j1.showInfo();
        j1.jump();
    }
}

