package ru.job4j.food;

import java.util.List;

public interface Store {
    boolean add(Food food, double usedPercent);

    List<Food> getFoods();

    List<Food> extractAll();
}
