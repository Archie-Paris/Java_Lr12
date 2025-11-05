package com.example.geometry;

public class Треугольник extends Фигура {
    private double a, b, c;

    public Треугольник(String цвет, double a, double b, double c) {
        super("Треугольник", цвет, 3); // 3 угла
        this.a = a; this.b = b; this.c = c;
    }

    @Override
    public double площадь() {
        double p = периметр() / 2.0;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    public double периметр() {
        return a + b + c;
    }

    @Override
    public String toString() {
        return super.toString() + ", стороны=(" + a + "," + b + "," + c + ")" +
                ", площадь=" + площадь() +
                ", периметр=" + периметр();
    }

    public void distructor(double a,double b,double c){
        a = 0;
        b = 0;
        c = 0;
    }



}
