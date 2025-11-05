package com.example.geometry;

public class Круг extends Фигура {
    private double радиус;

    public Круг(String цвет, double радиус) {
        super("Круг", цвет, 0); // у круга 0 углов
        this.радиус = радиус;
    }

    @Override
    public double площадь() {
        return Math.PI * радиус * радиус;
    }

    @Override
    public double периметр() {
        return 2 * Math.PI * радиус;
    }

    @Override
    public String toString() {
        return super.toString() + ", радиус=" + радиус +
                ", площадь=" + площадь() +
                ", периметр=" + периметр();
    }
}
