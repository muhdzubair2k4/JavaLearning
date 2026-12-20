package BankApplication.Models;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Scanner;

import BankApplication.Exceptions.InsufficientBalanceException;
import BankApplication.Exceptions.InvalidAgeException;
import BankApplication.Exceptions.WeakPasswordException;

public class SmartBankApp {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Map<String, User> USERS = new HashMap<>();
    private static User currentUser;

    public static void main(String[] args) {
        System.out.println("Smart Bank App");

        try {
            boolean running = true;

            while (running) {
                printMenu();
                int choice = readInt("Choose an option: ");

                switch (choice) {
                    case 1 -> createUser();
                    case 2 -> login();
                    case 3 -> deposit();
                    case 4 -> withdraw();
                    case 5 -> showBalance();
                    case 6 -> running = false;
                    default -> System.out.println("Invalid option. Please choose 1-6.");
                }

                System.out.println();
            }
        } catch (NoSuchElementException exception) {
            System.out.println("\nInput closed. Exiting.");
        }

        System.out.println("Thank you for using Smart Bank App.");
    }

    private static void printMenu() {
        System.out.println("1. Create user");
        System.out.println("2. Login");
        System.out.println("3. Deposit");
        System.out.println("4. Withdraw");
        System.out.println("5. View balance");
        System.out.println("6. Exit");
    }

    private static void createUser() {
        String name = readLine("Enter name: ");
        String password = readLine("Enter password: ");
        int age = readInt("Enter age: ");

        try {
            User user = new User(name, password, age);

            if (USERS.putIfAbsent(user.getName(), user) != null) {
                System.out.println("A user with that name already exists.");
                return;
            }

            System.out.println("User created successfully. Please log in.");
        } catch (InvalidAgeException | WeakPasswordException | IllegalArgumentException exception) {
            System.out.println("Could not create user: " + exception.getMessage());
        }
    }

    private static void login() {
        String name = readLine("Enter name: ");
        String password = readLine("Enter password: ");

        User user = USERS.get(name.trim());

        if (user != null && user.checkPassword(password)) {
            currentUser = user;
            System.out.println("Login successful. Welcome, " + user.getName() + ".");
        } else {
            System.out.println("Invalid username or password.");
        }
    }

    private static void deposit() {
        if (!isLoggedIn()) {
            return;
        }

        double amount = readDouble("Enter amount to deposit: ");

        try {
            currentUser.getAccount().deposit(amount);
            System.out.printf("Deposit successful. New balance: Rs. %.2f%n",
                    currentUser.getAccount().getBalance());
        } catch (IllegalArgumentException exception) {
            System.out.println("Deposit failed: " + exception.getMessage());
        }
    }

    private static void withdraw() {
        if (!isLoggedIn()) {
            return;
        }

        double amount = readDouble("Enter amount to withdraw: ");

        try {
            currentUser.getAccount().withdraw(amount);
            System.out.printf("Withdrawal successful. New balance: Rs. %.2f%n",
                    currentUser.getAccount().getBalance());
        } catch (InsufficientBalanceException | IllegalArgumentException exception) {
            System.out.println("Withdrawal failed: " + exception.getMessage());
        }
    }

    private static void showBalance() {
        if (!isLoggedIn()) {
            return;
        }

        System.out.printf("Current balance: Rs. %.2f%n", currentUser.getAccount().getBalance());
    }

    private static boolean isLoggedIn() {
        if (currentUser == null) {
            System.out.println("Please log in first.");
            return false;
        }

        return true;
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            String value = readLine(prompt).trim();

            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            String value = readLine(prompt).trim();

            try {
                return Double.parseDouble(value);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid amount.");
            }
        }
    }
}
