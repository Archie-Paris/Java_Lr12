package org.example.food;

public class Fruit extends Food {
    public Fruit(String name) {
        super(name);
    }
    @Override
    public String toString(){
        return ("Фрукты "+ super.toString());
    }
}