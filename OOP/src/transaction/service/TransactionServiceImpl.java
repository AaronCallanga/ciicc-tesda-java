package transaction.service;

import transaction.Transaction;
import transaction.repository.TransactionRepository;

import java.util.List;
import java.util.Optional;

public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    @Override
    public Transaction addTransaction(Transaction transaction) {
        return transactionRepository.add(transaction);
    }

    @Override
    public Transaction getTransactionById(String transactionId) {
        return transactionRepository.getById(transactionId)
                .orElseThrow(() -> new RuntimeException("Transaction not found with the ID: " + transactionId));
    }

    @Override
    public void deleteTransactionById(String transactionId) {
        transactionRepository.deleteById(transactionId);
    }

    @Override
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
}
