package ru.job4j.srp;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    // данный метод нужно вынести в отдельный класс
    public void printResult(int result) {
        System.out.println("Результат: " + result);
    }
}