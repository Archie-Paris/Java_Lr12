package org.example;

public class Tests {
    public static void main(String[] args) {

        try {
            CreateFile.run();
        } catch (Exception e) {
            System.err.println("[Задание 1] Ошибка: " + e.getMessage());
            e.printStackTrace();
        }

        try {
            AvgTemp.run();
        } catch (Exception e) {
            System.err.println("[Задание 2] Ошибка: " + e.getMessage());
            e.printStackTrace();
        }

        try {
            TextFile.run();
        } catch (Exception e) {
            System.err.println("[Задание 3 (вар. 15)] Ошибка: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("\nГотово.");
    }
}
