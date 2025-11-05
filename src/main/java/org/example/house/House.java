package org.example.house;

class House {
    private Window[] windows;
    private Door[] doors;

    public House(int windowCount, int doorCount) {
        windows = new Window[windowCount];
        doors = new Door[doorCount];
        for (int i = 0; i < windowCount; i++) {
            windows[i] = new Window(false);
        }
        for (int i = 0; i < doorCount; i++) {
            doors[i] = new Door(false);
        }
    }

    public void lockHouse() {
        for (Door d : doors) {
            d.lock();
        }
        System.out.println("Дом закрыт на ключ!");
    }

    public void showCounts() {
        System.out.println("Количество окон: " + windows.length);
        System.out.println("Количество дверей: " + doors.length);
    }

    public static void main(String[] args) {
        House home = new House(5, 2);
        home.showCounts();
        home.lockHouse();
    }
}
