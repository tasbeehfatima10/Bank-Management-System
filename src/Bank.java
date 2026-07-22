import java.util.ArrayList;

/**
 * Handles all banking operations such as creating accounts, deposits,
 * withdrawals, searching, and displaying details.
 * Acts as the central controller between Main and Account.
 */
public class Bank {

    // List that stores all accounts created in the system
    private ArrayList<Account> accountList;

    // Counter used to generate unique account numbers
    private int nextAccountNumber;

    /**
     * Constructor initializes an empty account list.
     * Account numbers start from 1001 for a professional look.
     */
    public Bank() {
        accountList = new ArrayList<>();
        nextAccountNumber = 1001;
    }

    /**
     * Creates a new account with a system-generated unique account number.
     *
     * @param holderName     name of the account holder
     * @param openingBalance initial deposit amount
     * @return the newly created Account object
     */
    public Account createAccount(String holderName, double openingBalance) {
        Account newAccount = new Account(nextAccountNumber, holderName, openingBalance);
        accountList.add(newAccount);
        nextAccountNumber++; // Ensure the next account gets a unique number
        return newAccount;
    }

    /**
     * Searches for an account using its account number.
     *
     * @param accountNumber the account number to search for
     * @return the matching Account, or null if not found
     */
    public Account searchAccount(int accountNumber) {
        for (Account account : accountList) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null; // Account not found
    }

    /**
     * Deposits money into a given account after validation.
     *
     * @return a message describing the result of the operation
     */
    public String depositMoney(int accountNumber, double amount) {
        Account account = searchAccount(accountNumber);

        if (account == null) {
            return "Error: Account not found for Account Number " + accountNumber;
        }
        if (amount <= 0) {
            return "Error: Deposit amount must be greater than zero.";
        }

        account.deposit(amount);
        return "Success: Rs. " + String.format("%.2f", amount) + " deposited successfully.";
    }

    /**
     * Withdraws money from a given account after validation.
     *
     * @return a message describing the result of the operation
     */
    public String withdrawMoney(int accountNumber, double amount) {
        Account account = searchAccount(accountNumber);

        if (account == null) {
            return "Error: Account not found for Account Number " + accountNumber;
        }
        if (amount <= 0) {
            return "Error: Withdrawal amount must be greater than zero.";
        }
        if (amount > account.getBalance()) {
            return "Error: Insufficient balance. Available balance is Rs. "
                    + String.format("%.2f", account.getBalance());
        }

        account.withdraw(amount);
        return "Success: Rs. " + String.format("%.2f", amount) + " withdrawn successfully.";
    }

    /**
     * Retrieves the transaction history of a given account.
     *
     * @return list of transactions, or null if the account does not exist
     */
    public ArrayList<String> getTransactionHistory(int accountNumber) {
        Account account = searchAccount(accountNumber);
        if (account == null) {
            return null;
        }
        return account.getTransactionHistory();
    }

    /**
     * Returns the total number of accounts currently in the bank.
     */
    public int getTotalAccounts() {
        return accountList.size();
    }

    /**
     * Checks whether an account number already exists.
     * (Useful if account numbers were ever entered manually.)
     */
    public boolean isAccountNumberTaken(int accountNumber) {
        return searchAccount(accountNumber) != null;
    }
}
