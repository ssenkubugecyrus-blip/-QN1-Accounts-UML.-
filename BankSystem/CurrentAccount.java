/**
 * CurrentAccount.java
 *
 * Extends Account. Rule: balance may go negative, but never further
 * negative than the account's overdraft limit.
 */
public class CurrentAccount extends Account {

    // - overdraftLimit : double  (a positive number representing how far
    //                             into the negatives the balance may go)
    private double overdraftLimit;

    public CurrentAccount(String accountNumber, double balance, double overdraftLimit) {
        super(accountNumber, balance);
        if (overdraftLimit < 0) {
            throw new IllegalArgumentException("Overdraft limit cannot be negative");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // + withdraw(amount: double) : boolean
    // Allowed to go negative, but not beyond -overdraftLimit.
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            return false;
        }
        if (balance - amount < -overdraftLimit) {
            return false; // would exceed overdraft limit -> refuse
        }
        balance -= amount;
        return true;
    }
}
