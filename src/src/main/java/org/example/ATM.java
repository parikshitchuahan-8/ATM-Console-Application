package org.example;

import java.util.Scanner;

public class ATM {
    private Bank bank;
    private Scanner scanner;

    public ATM(Bank bank) {
        this.bank = bank;
        scanner = new Scanner(System.in);
    }

    public void start(User user) {
        int choice;
        do {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Transfer");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Choose option: ");

            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Balance: ₹" + user.getBalance());
                case 2 -> {
                    System.out.print("Enter amount: ");
                    user.deposit(scanner.nextDouble());
                }
                case 3 -> {
                    System.out.print("Enter amount: ");
                    if (!user.withdraw(scanner.nextDouble())) {
                        System.out.println("Insufficient balance!");
                    }
                }
                case 4 -> {
                    System.out.print("Enter receiver ID: ");
                    String rid = scanner.next();
                    User receiver = bank.getUser(rid);
                    if (receiver == null) {
                        System.out.println("Invalid receiver!");
                        break;
                    }
                    System.out.print("Enter amount: ");
                    user.transfer(receiver, scanner.nextDouble());
                }
                case 5 -> user.showTransactionHistory();
                case 6 -> System.out.println("Thank you for using ATM!");
                default -> System.out.println("Invalid option!");
            }
        } while (choice != 6);
    }
}
