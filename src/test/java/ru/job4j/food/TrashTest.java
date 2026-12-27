package ru.job4j.food;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class TrashTest {
    public Store store = new Trash();
    public LocalDate start = LocalDate.of(2026, 1, 1);
    public Food food = new Beer("Beer", start, start.plusDays(9), 150);

    @Test
    void whenExpiredThenStored() {
        assertThat(store.add(food, 99.9)).isFalse();
        assertThat(store.add(food, 100)).isTrue();
        assertThat(store.getFoods()).containsExactly(food);
    }
}
