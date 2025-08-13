package transaction.repository;

import transaction.Transaction;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class TransactionRepositoryImpl implements TransactionRepository {

    List<Transaction> transactionList = new ArrayList<Transaction>();

    @Override
    public Transaction add(Transaction transaction) {
        transactionList.add(transaction);
        return transaction;
    }

    @Override
    public Optional<Transaction> getById(String transactionId) {
        return transactionList.stream()
                              .filter(transaction -> transaction.getTransactionId().equals(transactionId))
                              .findFirst();
    }

    @Override
    public void deleteById(String transactionId) {
        transactionList.removeIf(transaction -> transaction.getTransactionId().equals(transactionId));
    }

    @Override
    public List<Transaction> findAll() {
        return transactionList;
    }
}
