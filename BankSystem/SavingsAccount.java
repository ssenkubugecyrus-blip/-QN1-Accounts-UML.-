/**
 * SavingsAccount.java
 *
 * Extends Account. Rule: balance may never go below zero.
 * Also supports addInterest(), which grows the balance by rate% of itself.
 */
public class SavingsAccount extends Account {

    // - interestRate : double   (stored as a percentage, e.g. 5.0 means 5%)
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate) {
        super(accountNumber, balance);
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative");
        }
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // + withdraw(amount: double) : boolean
    // Refuses any withdrawal that would push the balance below zero.
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false; // invalid request
        }
        if (balance - amount < 0) {
            return false; // would overdraw a savings account -> refuse
        }
        balance -= amount;
        return true;
    }

    // + addInterest() : void
    // Adds rate% of the current balance to the balance.
    public void addInterest() {
        balance += balance * (interestRate / 100.0);
    }
}
