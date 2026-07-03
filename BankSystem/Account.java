/**
 * Account.java
 *
 * {abstract} Account
 * -------------------
 * Realizes Statement (must supply generateStatement()).
 * withdraw() is declared {abstract} because SavingsAccount and
 * CurrentAccount each enforce a different withdrawal rule.
 */
public abstract class Account implements Statement {

    // - accountNumber : String (private)
    // # balance : double (protected -> visible to subclasses)
    private String accountNumber;
    protected double balance;

    public Account(String accountNumber, double balance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty");
        }
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // + getAccountNumber() : String
    public String getAccountNumber() {
        return accountNumber;
    }

    // + getBalance() : double
    public double getBalance() {
        return balance;
    }

    // + deposit(amount: double) : void
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        balance += amount;
    }

    // + withdraw(amount: double) : boolean {abstract}
    // Each concrete subclass decides how far the balance is allowed to fall.
    public abstract boolean withdraw(double amount);

    // + generateStatement() : String (fulfils the Statement interface)
    @Override
    public String generateStatement() {
        return String.format("Account Number: %s | Current Balance: %.2f",
                accountNumber, balance);
    }
}
