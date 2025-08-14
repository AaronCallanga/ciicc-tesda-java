package transaction.service;

import transaction.Transaction;

import java.util.List;
import java.util.Optional;

public interface TransactionService {
    Transaction addTransaction(Transaction transaction);
    Transaction getTransactionById(String transactionId);
    void deleteTransactionById(String transactionId);
    List<Transaction> getAllTransactions();
}
