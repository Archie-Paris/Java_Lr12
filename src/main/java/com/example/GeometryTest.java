package com.example;

import com.example.geometry.*;

public class GeometryTest {
    public static void main(String[] args) {
        Фигура f1 = new Круг("Красный", 10);
        Фигура f2 = new Прямоугольник("Синий", 5, 8);
        Фигура f3 = new Треугольник("Зелёный", 3, 4, 5);

        System.out.println(f1);
        System.out.println(f2);
        System.out.println(f3);
    }
}
