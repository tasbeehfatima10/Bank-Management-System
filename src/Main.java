import java.util.ArrayList;
import java.util.Scanner;

/**
 * Entry point of the Bank Management System.
 * Displays a menu-driven console interface and delegates
 * all banking operations to the Bank class.
 */
public class Main {

    // Shared Scanner object for reading user input
    private static Scanner scanner = new Scanner(System.in);

    // The bank instance that manages all accounts
    private static Bank bank = new Bank();

    public static void main(String[] args) {
        displayWelcomeBanner();

        boolean running = true;
        while (running) {
            displayMenu();
            int choice = readIntInput("Enter your choice: ");

            switch (choice) {
                case 1:
                    handleCreateAccount();
                    break;
                case 2:
                    handleDeposit();
                    break;
                case 3:
                    handleWithdraw();
                    break;
                case 4:
                    handleViewAccountDetails();
                    break;
                case 5:
                    handleTransactionHistory();
                    break;
                case 6:
                    handleSearchAccount();
                    break;
                case 7:
                    running = false;
                    displayExitMessage();
                    break;
                default:
                    System.out.println("\nInvalid choice! Please select an option between 1 and 7.\n");
            }
        }

        scanner.close();
    }

    // ---------------------------------------------------------------
    // Display Methods
    // ---------------------------------------------------------------

    /**
     * Displays a welcome banner when the application starts.
     */
    private static void displayWelcomeBanner() {
        System.out.println("=============================================");
        System.out.println("     WELCOME TO BANK MANAGEMENT SYSTEM");
        System.out.println("=============================================");
        System.out.println("        Manage your accounts with ease\n");
    }

    /**
     * Displays the main menu.
     */
    private static void displayMenu() {
        System.out.println("=============================");
        System.out.println("     BANK MANAGEMENT SYSTEM");
        System.out.println("=============================");
        System.out.println("1. Create Account");
        System.out.println("2. Deposit Money");
        System.out.println("3. Withdraw Money");
        System.out.println("4. View Account Details");
        System.out.println("5. Transaction History");
        System.out.println("6. Search Account");
        System.out.println("7. Exit");
        System.out.println("=============================");
    }

    /**
     * Displays a farewell message along with total account count before exiting.
     */
    private static void displayExitMessage() {
        System.out.println("\n=============================================");
        System.out.println("Total Accounts in the Bank : " + bank.getTotalAccounts());
        System.out.println("Thank you for using Bank Management System!");
        System.out.println("=============================================");
    }

    // ---------------------------------------------------------------
    // Menu Option Handlers
    // ---------------------------------------------------------------

    /**
     * Handles creation of a new account with validated input.
     */
    private static void handleCreateAccount() {
        System.out.println("\n----- Create New Account -----");

        String holderName = readNonEmptyString("Enter Account Holder Name: ");
        double openingBalance = readNonNegativeDouble("Enter Opening Balance: Rs. ");

        Account newAccount = bank.createAccount(holderName, openingBalance);

        System.out.println("\nAccount created successfully!");
        System.out.println("Your Account Number is: " + newAccount.getAccountNumber());
        System.out.println("-------------------------------\n");
    }

    /**
     * Handles depositing money into an existing account.
     */
    private static void handleDeposit() {
        System.out.println("\n----- Deposit Money -----");

        int accountNumber = readIntInput("Enter Account Number: ");
        double amount = readNonNegativeDouble("Enter Deposit Amount: Rs. ");

        String result = bank.depositMoney(accountNumber, amount);
        System.out.println("\n" + result + "\n");
    }

    /**
     * Handles withdrawing money from an existing account.
     */
    private static void handleWithdraw() {
        System.out.println("\n----- Withdraw Money -----");

        int accountNumber = readIntInput("Enter Account Number: ");
        double amount = readNonNegativeDouble("Enter Withdrawal Amount: Rs. ");

        String result = bank.withdrawMoney(accountNumber, amount);
        System.out.println("\n" + result + "\n");
    }

    /**
     * Displays full details of a searched account.
     */
    private static void handleViewAccountDetails() {
        System.out.println("\n----- View Account Details -----");

        int accountNumber = readIntInput("Enter Account Number: ");
        Account account = bank.searchAccount(accountNumber);

        if (account == null) {
            System.out.println("\nError: Account not found for Account Number " + accountNumber + "\n");
        } else {
            System.out.println("\n--- Account Details ---");
            System.out.println(account.getAccountDetails());
            System.out.println("-----------------------\n");
        }
    }

    /**
     * Displays the complete transaction history of an account.
     */
    private static void handleTransactionHistory() {
        System.out.println("\n----- Transaction History -----");

        int accountNumber = readIntInput("Enter Account Number: ");
        ArrayList<String> history = bank.getTransactionHistory(accountNumber);

        if (history == null) {
            System.out.println("\nError: Account not found for Account Number " + accountNumber + "\n");
            return;
        }

        System.out.println("\n--- Transactions for Account " + accountNumber + " ---");
        if (history.isEmpty()) {
            System.out.println("No transactions recorded yet.");
        } else {
            for (int i = 0; i < history.size(); i++) {
                System.out.println((i + 1) + ". " + history.get(i));
            }
        }
        System.out.println("-------------------------------------\n");
    }

    /**
     * Searches for an account and displays a short summary.
     */
    private static void handleSearchAccount() {
        System.out.println("\n----- Search Account -----");

        int accountNumber = readIntInput("Enter Account Number: ");
        Account account = bank.searchAccount(accountNumber);

        if (account == null) {
            System.out.println("\nNo account found with Account Number " + accountNumber + "\n");
        } else {
            System.out.println("\nAccount Found!");
            System.out.println(account.getAccountDetails());
            System.out.println();
        }
    }

    // ---------------------------------------------------------------
    // Input Validation Helper Methods
    // ---------------------------------------------------------------

    /**
     * Reads an integer from the user, re-prompting until valid input is given.
     */
    private static int readIntInput(String prompt) {
        int value = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print(prompt);
                value = Integer.parseInt(scanner.nextLine().trim());
                validInput = true;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a whole number.");
            }
        }
        return value;
    }

    /**
     * Reads a non-negative double value from the user (used for money amounts).
     */
    private static double readNonNegativeDouble(String prompt) {
        double value = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print(prompt);
                value = Double.parseDouble(scanner.nextLine().trim());

                if (value < 0) {
                    System.out.println("Amount cannot be negative. Please try again.");
                } else {
                    validInput = true;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid amount (e.g., 1500.50).");
            }
        }
        return value;
    }

    /**
     * Reads a non-empty string from the user, re-prompting if left blank.
     */
    private static String readNonEmptyString(String prompt) {
        String value;

        while (true) {
            System.out.print(prompt);
            value = scanner.nextLine().trim();

            if (value.isEmpty()) {
                System.out.println("This field cannot be empty. Please try again.");
            } else {
                return value;
            }
        }
    }
}