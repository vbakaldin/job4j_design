package ru.job4j.srp;

public class User {

    private String name;
    private String email;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public void changeEmail(String email) {
        this.email = email;
    }

    // данный метод нужно вынести в отдельный класс
    public boolean checkPassword(String password) {
        return password.length() >= 8;
    }
}