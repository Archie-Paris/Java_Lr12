package org.example.food;

public class Food {
    private final String name;

    protected Food(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

@Override
    public String toString(){
        return ("Еда "+ name);
}


}
