package ru.job4j.food;

public class Warehouse extends AbstractStore {

    @Override
    public boolean accepts(double usedPercent) {
        return usedPercent < 25;
    }
}
