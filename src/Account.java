import java.util.ArrayList;

/**
 * Represents a single bank account.
 * Stores account details and maintains a complete transaction history.
 */
public class Account {

    // ---------- Private fields (Encapsulation) ----------
    private int accountNumber;
    private String accountHolderName;
    private double balance;
    private ArrayList<String> transactionHistory;

    /**
     * Constructor to create a new account with an opening balance.
     *
     * @param accountNumber     unique identifier for the account
     * @param accountHolderName name of the account holder
     * @param openingBalance    initial deposit amount
     */
    public Account(int accountNumber, String accountHolderName, double openingBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = openingBalance;
        this.transactionHistory = new ArrayList<>();

        // Record the opening balance as the first transaction
        this.transactionHistory.add("Account Opened with Balance: Rs. " + String.format("%.2f", openingBalance));
    }

    // ---------- Getters ----------
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    public ArrayList<String> getTransactionHistory() {
        return transactionHistory;
    }

    // ---------- Setters ----------
    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    /**
     * Increases the balance and records the deposit transaction.
     * Validation of the amount is handled by the Bank class.
     */
    public void deposit(double amount) {
        this.balance += amount;
        transactionHistory.add("Deposit: Rs. " + String.format("%.2f", amount)
                + " | New Balance: Rs. " + String.format("%.2f", balance));
    }

    /**
     * Decreases the balance and records the withdrawal transaction.
     * Validation of the amount is handled by the Bank class.
     */
    public void withdraw(double amount) {
        this.balance -= amount;
        transactionHistory.add("Withdrawal: Rs. " + String.format("%.2f", amount)
                + " | New Balance: Rs. " + String.format("%.2f", balance));
    }

    /**
     * Returns a neatly formatted string of account details.
     */
    public String getAccountDetails() {
        return "Account Number   : " + accountNumber + "\n"
                + "Account Holder   : " + accountHolderName + "\n"
                + "Current Balance  : Rs. " + String.format("%.2f", balance);
    }
}
