package ru.job4j.food;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public abstract class Food {
    private final String name;
    private final LocalDate createDate;
    private final LocalDate expiryDate;
    private final double price;
    private int discount;

    protected Food(String name, LocalDate createDate, LocalDate expiryDate, double price) {
        this.name = name;
        this.createDate = createDate;
        this.expiryDate = expiryDate;
        this.price = price;
    }

    public double usedPercent(LocalDate today) {
        double dateTotal = ChronoUnit.DAYS.between(createDate, expiryDate) + 1;
        double dateCurrent = ChronoUnit.DAYS.between(createDate, today);
        return 100.0 * dateCurrent / dateTotal;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price * (100 - discount) / 100;
    }

    public int getDiscount() {
        return discount;
    }

    public void setDiscount(int discount) {
        this.discount = discount;
    }
}
