package org.example.marine;

public class ViewTest {
    public static void main(String[] args) {
        MarineAnimal shark = new Shark();
        MarineAnimal dolphin = new Dolphin();
        Shark babyShark = new Shark();
        shark.swim();
        dolphin.swim();
    }
}