package ru.job4j.food;

public class Shop extends AbstractStore {

    @Override
    public boolean accepts(double usedPercent) {
        return usedPercent >= 25 && usedPercent < 100;
    }

    @Override
    public boolean add(Food food, double usedPercent) {
        boolean added = super.add(food, usedPercent);
        if (added && usedPercent > 75) {
            food.setDiscount(20);
        }
        return added;
    }
}
