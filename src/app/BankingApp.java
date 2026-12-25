
package app;

import java.util.Scanner;
import model.BankAccount;

public class BankingApp {

    private BankAccount account;
    private Scanner scanner;

    // Constructor
    public BankingApp() {
        account = new BankAccount(1001, "Aarti", 5000.00);
        scanner = new Scanner(System.in);
    }

    // Display banking menu
    public void displayMenu() {
        System.out.println("\n========== BANKING APPLICATION ==========");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Account Balance");
        System.out.println("4. Exit");
        System.out.println("=========================================");
    }

    // Read valid integer input
    private int readChoice() {
        while (true) {
            try {
                System.out.print("Enter your choice: ");
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a number.");
            }
        }
    }

    // Read valid amount
    private double readAmount() {
        while (true) {
            try {
                System.out.print("Enter amount: ");
                double amount = Double.parseDouble(scanner.nextLine().trim());

                if (Double.isNaN(amount) || Double.isInfinite(amount)) {
                    System.out.println("Please enter a valid amount.");
                } else {
                    return amount;
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid amount! Please enter a numeric value.");
            }
        }
    }

    // Perform banking operations
    public void start() {

        boolean running = true;

        System.out.println("\nWelcome to Banking Application!");

        while (running) {

            displayMenu();
            int choice = readChoice();

            switch (choice) {

                case 1:
                    System.out.println("\n----- DEPOSIT MONEY -----");
                    account.deposit(readAmount());
                    break;

                case 2:
                    System.out.println("\n----- WITHDRAW MONEY -----");
                    account.withdraw(readAmount());
                    break;

                case 3:
                    account.displayBalance();
                    break;

                case 4:
                    System.out.println("\nThank you for using our Banking Application!");
                    System.out.println("Exiting application...");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid choice! Please select between 1 and 4.");
            }
        }
    }

    public void closeScanner() {
        scanner.close();
    }
}
