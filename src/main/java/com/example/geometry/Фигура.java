package com.example.geometry;

public abstract class Фигура {
    private String название;
    private String цвет;
    private int количествоУглов;

    public Фигура(String название, String цвет, int количествоУглов) {
        this.название = название;
        this.цвет = цвет;
        this.количествоУглов = количествоУглов;
    }

    public String getНазвание() { return название; }
    public void setНазвание(String название) { this.название = название; }

    public String getЦвет() { return цвет; }
    public void setЦвет(String цвет) { this.цвет = цвет; }

    public int getКоличествоУглов() { return количествоУглов; }
    public void setКоличествоУглов(int количествоУглов) { this.количествоУглов = количествоУглов; }

    public abstract double площадь();
    public abstract double периметр();

    @Override
    public String toString() {
        return "Фигура{" +
                "название='" + название + '\'' +
                ", цвет='" + цвет + '\'' +
                ", количествоУглов=" + количествоУглов +
                '}';
    }

}
