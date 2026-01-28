package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();

        System.out.println("=== Welcome to ATM ===");
        System.out.print("Enter User ID: ");
        String userId = sc.next();

        System.out.print("Enter PIN: ");
        String pin = sc.next();

        User user = bank.authenticate(userId, pin);
        if (user == null) {
            System.out.println("Invalid credentials!");
            return;
        }

        ATM atm = new ATM(bank);
        atm.start(user);
    }
}
