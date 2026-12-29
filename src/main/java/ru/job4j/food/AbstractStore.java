package ru.job4j.food;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractStore implements Store {
    private final List<Food> foods = new ArrayList<>();

    public abstract boolean accepts(double usedPercent);

    @Override
    public boolean add(Food food, double usedPercent) {
        if (!accepts(usedPercent)) {
            return false;
        }
        foods.add(food);
        return true;
    }

    @Override
    public List<Food> getFoods() {
        return List.copyOf(foods);
    }

    @Override
    public List<Food> extractAll() {
        List<Food> result = getFoods();
        foods.clear();
        return result;
    }
}
