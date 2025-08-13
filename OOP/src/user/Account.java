package user;

import transaction.Transaction;

import java.util.List;

public class Account extends User {
    private double balance;
    private String accountNumber;
    private List<Transaction> transactionList;

    public Account(AccountBuilder builder) {
        super(builder);
        this.balance = builder.balance;
        this.accountNumber = builder.accountNumber;
        this.transactionList = builder.transactionList;
    }

    public static class AccountBuilder extends User.UserBuilder{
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
        public User build() {
            return new Account(this);
        }
    }
}
