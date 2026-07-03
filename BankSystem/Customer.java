import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Customer.java
 *
 * Aggregation: a Customer holds a collection of Account objects
 * (Customer "1" -- "0..*" Account). Accounts are NOT created inside
 * Customer's constructor -- they are built independently and then
 * attached, which is exactly what aggregation (hollow diamond) means:
 * the Account could exist without this particular Customer object.
 */
public class Customer {

    // - customerId : String
    // - name       : String
    // - accounts   : List<Account>
    private String customerId;
    private String name;
    private List<Account> accounts;

    public Customer(String customerId, String name) {
        this.customerId = customerId;
        this.name = name;
        this.accounts = new ArrayList<>();
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    // + addAccount(account: Account) : void
    public void addAccount(Account account) {
        if (account == null) {
            throw new IllegalArgumentException("Cannot add a null account");
        }
        accounts.add(account);
    }

    // + getAccounts() : List<Account>   (read-only view)
    public List<Account> getAccounts() {
        return Collections.unmodifiableList(accounts);
    }

    // + totalWorth() : double
    // Sums the balances of every account this customer holds.
    public double totalWorth() {
        double total = 0.0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%s, name=%s, accounts=%d]",
                customerId, name, accounts.size());
    }
}
