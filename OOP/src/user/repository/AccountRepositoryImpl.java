package user.repository;

import user.Account;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountRepositoryImpl implements AccountRepository {

    private List<Account> accounts = new ArrayList<Account>();

    @Override
    public Account add(Account account) {
        accounts.add(account);
        return account;
    }

    @Override
    public Optional<Account> findByAccountNumber(String accountNumber) {
        return accounts.stream()
                       .filter(account -> account.getAccountNumber().equals(accountNumber))
                       .findFirst();
    }

    @Override
    public void removeByAccountNumber(String accountNumber) {
        accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber));
    }

    @Override
    public List<Account> findAll() {
        return accounts;
    }
}
