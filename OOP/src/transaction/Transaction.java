package transaction;

import java.time.LocalDateTime;

public class Transaction {

    private String transactionId;
    private String accountNumber;
    private TransactionType transactionType;
    private double amount;
    private LocalDateTime transactionDate;

    public Transaction(TransactionBuilder transactionBuilder) {
        this.transactionId = transactionBuilder.transactionId;
        this.accountNumber = transactionBuilder.accountNumber;
        this.transactionType = transactionBuilder.transactionType;
        this.amount = transactionBuilder.amount;
        this.transactionDate = transactionBuilder.transactionDate;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDateTime transactionDate) {
        this.transactionDate = transactionDate;
    }

    public static class TransactionBuilder {
        private String transactionId;
        private String accountNumber;
        private TransactionType transactionType;
        private double amount;
        private LocalDateTime transactionDate;

        public TransactionBuilder setTransactionId(String transactionId) {
            this.transactionId = transactionId;
            return this;
        }
        public TransactionBuilder setAccountNumber(String accountNumber) {
            this.accountNumber = accountNumber;
            return this;
        }
        public TransactionBuilder setTransactionType(TransactionType transactionType) {
            this.transactionType = transactionType;
            return this;
        }
        public TransactionBuilder setAmount(double amount) {
            this.amount = amount;
            return this;
        }
        public TransactionBuilder setTransactionDate(LocalDateTime transactionDate) {
            this.transactionDate = transactionDate;
            return this;
        }
        public Transaction build() {
            return new Transaction(this);
        }
    }
}

// override toString, and use it in Display static method util