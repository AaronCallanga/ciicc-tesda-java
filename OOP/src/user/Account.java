package user;

import transaction.Transaction;

import java.util.List;

public class Account extends User {
    private double balance;
    private String accountNumber;
    private List<Transaction> transactionList;


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }
}
