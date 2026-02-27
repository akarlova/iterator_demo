package practice.task3;

public class TestBankAccount {
    public static void main(String[] args) {
        BankAccount account1 = new BankAccount(1000);
        BankAccount account2 = new BankAccount(500);

        System.out.println("Bank Account 1, current balance: " + account1);
        System.out.println("Bank Account 2, current balance: " + account2);
        System.out.println("Total Balance: " + BankAccount.getTotalBalance());
        System.out.println("*".repeat(20));

        account1.deposit(500);
        account2.withdraw(300);
        account2.deposit(1200);
        System.out.println("Bank Account 1, current balance: " + account1);
        System.out.println("Bank Account 2, current balance: " + account2);
        System.out.println("Total Balance: " + BankAccount.getTotalBalance());
        System.out.println("*".repeat(20));

        account1.applyInterest();
        account2.applyInterest();
        System.out.println("Interest Rate: " + BankAccount.getInterestRate());
        System.out.println("Bank Account 1, current balance: " + account1);
        System.out.println("Bank Account 2, current balance: " + account2);
        System.out.println("Total Balance: " + BankAccount.getTotalBalance());
        System.out.println("*".repeat(20));
    }
}
