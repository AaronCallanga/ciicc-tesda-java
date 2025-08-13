package user.repository;

import user.Account;

import java.util.List;
import java.util.Optional;

public interface AccountRepository {
    Account add(Account account);
    Optional<Account> findByAccountNumber(String accountNumber);
    void removeByAccountNumber(String accountNumber);
    List<Account> findAll();
    // update??
}
