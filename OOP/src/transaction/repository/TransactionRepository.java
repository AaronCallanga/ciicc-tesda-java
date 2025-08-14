package transaction.repository;

import Repository;
import transaction.Transaction;

// Repository<T> becomes Transaction, so all T = Transaction class
public interface TransactionRepository extends Repository<Transaction> {
    // Can add more method specifically for managing Transaction
}
