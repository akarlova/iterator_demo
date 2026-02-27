package practice.task3;

public class BankAccount {
    private double balance;
    private static double totalBalance = 0;
    public static final double interestRate = 0.05;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
        totalBalance += initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            totalBalance += amount;
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            totalBalance -= amount;
            return true;
        }
        return false;
    }
    public void applyInterest() {
        double interest = interestRate * balance;
        balance+=interest;
        totalBalance+=interest;
    }

    public static double getTotalBalance() {
        return totalBalance;
    }
    public static double getInterestRate() {
        return interestRate;
    }

    @Override
    public String toString() {
        return String.format("%.2f", balance);
    }
}
