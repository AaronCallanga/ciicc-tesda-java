package transaction.service;

import transaction.Transaction;
import transaction.TransactionType;
import transaction.repository.TransactionRepository;
import user.repository.AccountRepository;
import user.service.AccountService;
import user.service.AccountServiceImpl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private static TransactionService transactionService;

    public TransactionServiceImpl(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public static TransactionService getInstance(TransactionRepository transactionRepository) {
        if (transactionService == null) {
            transactionService = new TransactionServiceImpl(transactionRepository);
        }
        return transactionService;
    }

    @Override
    public Transaction addTransaction(String accountNumber, TransactionType transactionType, double amount) {
        int currentTransactionId = transactionRepository.getId();

        Transaction transaction = new Transaction.TransactionBuilder()
                .setTransactionId(String.valueOf(currentTransactionId))
                .setAccountNumber(accountNumber)
                .setTransactionType(transactionType)
                .setAmount(amount)
                .setTransactionDate(LocalDateTime.now())
                .build();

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

    @Override
    public List<Transaction> getTransactionsByAccountNumber(String accountNumber) {
        return transactionRepository.findByAccountNumber(accountNumber);
    }
}
