package ru.job4j.food;

public class Trash extends AbstractStore {

    @Override
    public boolean accepts(double usedPercent) {
        return usedPercent >= 100;
    }
}
