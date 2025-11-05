package org.example.marine;

public abstract class MarineAnimal {
    private final String name;

    protected MarineAnimal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract void swim();

}