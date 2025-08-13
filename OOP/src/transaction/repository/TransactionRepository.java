package transaction.repository;

import transaction.Repository;
import transaction.Transaction;

import java.util.List;
// Repository<T> becomes Transaction, so all T = Transaction class
public interface TransactionRepository extends Repository<Transaction> {
    // Can add more method specifically for managing Transaction
}
