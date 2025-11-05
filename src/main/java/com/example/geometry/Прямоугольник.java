package com.example.geometry;

public class Прямоугольник extends Фигура {
    private double ширина;
    private double высота;

    public Прямоугольник(String цвет, double ширина, double высота) {
        super("Прямоугольник", цвет, 4); // 4 угла
        this.ширина = ширина;
        this.высота = высота;
    }

    @Override
    public double площадь() {
        return ширина * высота;
    }

    @Override
    public double периметр() {
        return 2 * (ширина + высота);
    }

    @Override
    public String toString() {
        return super.toString() + ", ширина=" + ширина +
                ", высота=" + высота +
                ", площадь=" + площадь() +
                ", периметр=" + периметр();
    }
}
