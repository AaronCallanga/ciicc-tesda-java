package transaction.repository;

import base.Repository;
import transaction.Transaction;

import java.util.List;

// base.Repository<T> becomes Transaction, so all T = Transaction class
public interface TransactionRepository extends Repository<Transaction> {
    List<Transaction> findByAccountNumber(String accountNumber);
    // Can add more method specifically for managing Transaction
}
