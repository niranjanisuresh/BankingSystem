package banking;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {
    protected final int accountNumber;
    protected double balance;
    protected final Customer customer;
    protected final List<Transaction> transactionHistory;

    public Account(int accountNumber, Customer customer) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = 0;
        this.transactionHistory = new ArrayList<>();
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public abstract void deposit(double amount);

    public abstract boolean withdraw(double amount);

    public abstract void applyInterest();

    public List<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    protected void addTransaction(String type, double amount, Integer targetAccountNumber) {
        Transaction tx = new Transaction(type, amount, this.accountNumber, targetAccountNumber);
        transactionHistory.add(tx);
    }
}
