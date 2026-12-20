package BankApplication.Models;

import BankApplication.Exceptions.InvalidAgeException;
import BankApplication.Exceptions.WeakPasswordException;

public class User {

    private final String name;
    private final String password;
    private final int age;
    private final BankAccount account;

    public User(String name, String password, int age)
            throws InvalidAgeException, WeakPasswordException {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (age < 18) {
            throw new InvalidAgeException("Age must be at least 18.");
        }

        if (!isStrongPassword(password)) {
            throw new WeakPasswordException(
                    "Password must be at least 7 characters and contain a digit or symbol.");
        }

        this.name = name.trim();
        this.password = password;
        this.age = age;
        this.account = new BankAccount();
    }

    public static boolean isStrongPassword(String password) {
        return password != null
                && password.length() >= 7
                && password.matches(".*[0-9!@#$%^&*()].*");
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public BankAccount getAccount() {
        return account;
    }

    public boolean checkPassword(String inputPassword) {
        return password.equals(inputPassword);
    }
}
