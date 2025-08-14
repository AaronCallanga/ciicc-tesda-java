package user;

import transaction.Transaction;

import java.util.List;

public class Account extends User {
    private double balance;
    private String accountNumber;       // Main ID
    private List<Transaction> transactionList;

    public Account(AccountBuilder builder) {
        super(builder);
        this.balance = builder.balance;
        this.accountNumber = builder.accountNumber;
        this.transactionList = builder.transactionList;
    }

    @Override
    public String toString() {
        return "Account Number: " + getAccountNumber() +
                "\nName: " + getName() +
                "\nAge: " + getAge() +
                "\nGender: " + getGender() +
                "\nAddress: " + getAddress() +
                "\nPhone: " + getPhone() +
                "\nEmail: " + getEmail() +
                "\nBalance: " + getBalance() +
                "\n------------------------------";
    }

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

    public List<Transaction> getTransactionList() {
        return transactionList;
    }

    public void setTransactionList(List<Transaction> transactionList) {
        this.transactionList = transactionList;
    }

    public static class AccountBuilder extends User.UserBuilder<AccountBuilder> {
        private double balance;
        private String accountNumber;
        private List<Transaction> transactionList;

        public AccountBuilder setBalance(double balance) {
            this.balance = balance;
            return this;
        }

        public AccountBuilder setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }

        public AccountBuilder setTransactionList(List<Transaction> transactionList) {
            this.transactionList = transactionList;
            return this;
        }

        @Override
        protected AccountBuilder self() {
            return this;
        }

        // Allowed to change the return type because Account is a subclass of User
        @Override
        public Account build() {
            return new Account(this);
        }
    }
}
