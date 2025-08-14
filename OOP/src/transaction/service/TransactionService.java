package transaction.service;

import transaction.Transaction;
import transaction.TransactionType;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface TransactionService {
    Transaction addTransaction(String accountNumber, TransactionType transactionType, double amount);
    Transaction getTransactionById(String transactionId);
    void deleteTransactionById(String transactionId);
    List<Transaction> getAllTransactions();
    List<Transaction> getTransactionsByAccountNumber(String accountNumber);
}
