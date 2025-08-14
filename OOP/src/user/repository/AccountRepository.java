package user.repository;

import base.Repository;
import user.Account;

public interface AccountRepository extends Repository<Account> {
    Account update(String accountNumber, Account updatedAccount);
}
