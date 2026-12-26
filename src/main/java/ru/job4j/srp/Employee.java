package ru.job4j.srp;

public class Employee {

    private String name;
    private String position;

    public Employee(String name, String position) {
        this.name = name;
        this.position = position;
    }

    public void changePosition(String position) {
        this.position = position;
    }

    // данный метод нужно вынести в отдельный класс
    public boolean canApproveDocument() {
        return "Директор".equals(position);
    }
}