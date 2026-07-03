/**
 * Main.java
 *
 * Simple driver demonstrating polymorphism: both SavingsAccount and
 * CurrentAccount are stored as Account references, but withdraw()
 * dispatches to the correct overridden version at runtime.
 */
public class Main {
    public static void main(String[] args) {

        SavingsAccount savings = new SavingsAccount("SAV-001", 1000.0, 5.0); // 5% interest
        CurrentAccount current = new CurrentAccount("CUR-001", 200.0, 500.0); // 500 overdraft

        Customer cyrus = new Customer("C-100", "Cyrus");
        cyrus.addAccount(savings);
        cyrus.addAccount(current);

        System.out.println("--- Initial statements ---");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("\n--- Savings withdrawal rules ---");
        System.out.println("Withdraw 200 from savings: " + savings.withdraw(200));   // true
        System.out.println("Withdraw 5000 from savings: " + savings.withdraw(5000)); // false (would go negative)

        System.out.println("\n--- Current account overdraft rules ---");
        System.out.println("Withdraw 600 from current: " + current.withdraw(600));   // true, balance -> -400
        System.out.println("Withdraw 200 more: " + current.withdraw(200));           // false, would exceed -500 limit

        System.out.println("\n--- Adding interest ---");
        savings.addInterest();
        System.out.println(savings.generateStatement());

        System.out.println("\n--- Final statements ---");
        System.out.println(savings.generateStatement());
        System.out.println(current.generateStatement());

        System.out.println("\n--- Customer total worth ---");
        System.out.println(cyrus);
        System.out.println("Total worth: " + cyrus.totalWorth());
    }
}
