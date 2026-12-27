package ru.job4j.food;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class WarehouseTest {
    public Store store = new Warehouse();
    public LocalDate start = LocalDate.of(2026, 1, 1);
    public Food food = new Beer("Beer", start, start.plusDays(9), 150);

    @Test
    void whenLessThan25ThenStored() {
        assertThat(store.add(food, 24.9)).isTrue();
        assertThat(store.add(food, 25)).isFalse();
        assertThat(store.getFoods()).containsExactly(food);
    }
}
