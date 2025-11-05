package org.example.food;

import java.util.HashMap;
import java.util.Map;

public class Table {
    public static void main(String[] args) {
        Map<String, Food> foods = new HashMap<>();
        foods.put("Яблоко", new Fruit("Яблоко1"));
        foods.put("Банан", new Fruit("Бана1н"));
        foods.put("Морковь", new Vegetable("Мор1ковь"));
        foods.put("Огурец", new Vegetable("Огу1рец"));

        System.out.println("Ключи отображения (названия продуктов):");
        for (String key : foods.keySet()) {
            System.out.println(key);
        }

        System.out.println("Значения:");
        for (String key : foods.keySet()){
            Food food = foods.get(key);
            System.out.println(food);
        }

    }
}
