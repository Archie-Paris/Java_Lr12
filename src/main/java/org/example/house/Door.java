package org.example.house;

class Door {
    private boolean locked;

    public Door(boolean locked) {
        this.locked = locked;
    }

    public void lock() {
        locked = true;
    }

    public void unlock() {
        locked = false;
    }

    public boolean isLocked() {
        return locked;
    }
}