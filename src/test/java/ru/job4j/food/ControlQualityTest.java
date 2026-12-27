package ru.job4j.food;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class ControlQualityTest {
    public LocalDate today = LocalDate.of(2026, 12, 27);

    @Test
    void whenDifferentFoodGoToControl() {
        Store warehouse = new Warehouse();
        Store shop = new Shop();
        Store trash = new Trash();
        Store secondShop = new Shop();
        ControlQuality control = new ControlQuality(List.of(warehouse, shop, trash, secondShop));
        Food fresh = new Bread("Bread", today, today, 50);
        Food quarter = new Beer("Beer", today.minusDays(1), today.plusDays(2), 100);
        Food lastDay = new Beer("Beer", today.minusDays(4), today, 100);
        Food expired = new Bread("Bread", today.minusDays(3), today.minusDays(1), 50);

        control.distribute(fresh, today);
        control.distribute(quarter, today);
        control.distribute(lastDay, today);
        control.distribute(expired, today);

        assertThat(warehouse.getFoods()).containsExactly(fresh);
        assertThat(shop.getFoods()).containsExactly(quarter, lastDay);
        assertThat(quarter.getPrice()).isEqualTo(100);
        assertThat(lastDay.getPrice()).isEqualTo(80);
        assertThat(trash.getFoods()).containsExactly(expired);
        assertThat(secondShop.getFoods()).isEmpty();
    }
}
