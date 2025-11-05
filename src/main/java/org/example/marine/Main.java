package org.example.marine;

public class Main {
    public static void main(String[] args) {
        MarineAnimal shark = new Shark();
        MarineAnimal dolphin = new Dolphin();

        shark.swim();
        dolphin.swim();
    }
}