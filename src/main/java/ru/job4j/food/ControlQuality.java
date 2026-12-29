package ru.job4j.food;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControlQuality {
    private final List<Store> stores;

    public ControlQuality(List<Store> stores) {
        this.stores = stores;
    }

    public boolean distribute(Food food, LocalDate today) {
        double usedPercent = food.usedPercent(today);
        for (Store store : stores) {
            if (store.add(food, usedPercent)) {
                return true;
            }
        }
        return false;
    }

    public void resort() {
        LocalDate today = LocalDate.now();
        List<Food> foods = new ArrayList<>();
        for (Store store : stores) {
            foods.addAll(store.extractAll());
        }
        for (Food food : foods) {
            distribute(food, today);
        }
    }
}
