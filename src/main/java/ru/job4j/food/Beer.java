package ru.job4j.food;

import java.time.LocalDate;

public class Beer extends Food {
    public Beer(String name, LocalDate createDate, LocalDate expiryDate, double price) {
        super(name, createDate, expiryDate, price);
    }
}
