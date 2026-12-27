package ru.job4j.parking;

public abstract class Vehicle {
    public int size;

    public Vehicle(int size) {
        this.size = size;
    }

    public final int getSize() {
        return size;
    }
}
