package ru.job4j.food;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

class ShopTest {
    public Store store = new Shop();
    public LocalDate start = LocalDate.of(2026, 1, 1);
    public Food food = new Beer("Beer", start, start.plusDays(9), 150);

    @Test
    void whenOutsideRangeThenRejected() {
        assertThat(store.add(food, 24.9)).isFalse();
        assertThat(store.add(food, 100)).isFalse();
        assertThat(store.getFoods()).isEmpty();
    }

    @Test
    void whenWithoutDiscountThenFullPrice() {
        assertThat(store.add(food, 75)).isTrue();
        assertThat(food.getPrice()).isEqualTo(150);
    }

    @Test
    void whenMoreThan75ThenDiscount() {
        assertThat(store.add(food, 75.1)).isTrue();
        assertThat(food.getDiscount()).isEqualTo(20);
        assertThat(food.getPrice()).isEqualTo(120);
    }
}
