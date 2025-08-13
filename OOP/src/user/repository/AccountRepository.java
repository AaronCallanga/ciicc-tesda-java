package user.repository;

import transaction.Repository;
import user.Account;

import java.util.List;
import java.util.Optional;

public interface AccountRepository extends Repository<Account> {
    Account update(String accountNumber, Account updatedAccount);
}
