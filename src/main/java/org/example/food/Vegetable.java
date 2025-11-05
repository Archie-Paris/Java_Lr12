package org.example.food;

public class Vegetable extends Food {
    public Vegetable(String name) {
        super(name);
    }

    @Override
    public String toString(){
        return ("Овощи "+ super.toString());
    }
}