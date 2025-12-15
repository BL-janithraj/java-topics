package day11_12;

public class Account {
    private double balance;

    // Constructor
    public Account(double initialBalance) {
        if (initialBalance > 0.0) {
            balance = initialBalance;
        }
    }

    // Credit (deposit) method
    public void credit(double amount) {
        if (amount > 0.0) {
            balance += amount;
        }
    }

    // Debit (withdraw) method
    public void debit(double amount) {
        if (amount <= balance) {
            balance -= amount;
        } else {
            System.out.println("Debit amount exceeded account balance.");
        }
    }

    // Get balance
    public double getBalance() {
        return balance;
    }
}

