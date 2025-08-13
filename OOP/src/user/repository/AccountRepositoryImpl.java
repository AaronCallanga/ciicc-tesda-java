package user.repository;

import user.Account;
import user.Gender;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountRepositoryImpl implements AccountRepository {
    private static AccountRepository accountRepository;
    private List<Account> accounts = new ArrayList<>();

    // For Singleton pattern
    public static AccountRepository getInstance() {
        if (accountRepository == null) {
            accountRepository = new AccountRepositoryImpl();
        }
        return accountRepository;
    }

    @Override
    public Account add(Account account) {
        accounts.add(account);
        return account;
    }

    @Override
    public Optional<Account> getById(String accountNumber) {
        return accounts.stream()
                       .filter(account -> account.getAccountNumber().equals(accountNumber))
                       .findFirst();
    }

    @Override
    public void deleteById(String accountNumber) {
        accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber)); // try throws exception if account does not exist
    }

    @Override
    public List<Account> findAll() {
        return accounts;
    }

    @Override
    public Account update(String accountNumber, Account updatedAccount) {
        Account toUpdate = accounts.stream()
                                   .filter(account -> account.getAccountNumber().equals(accountNumber))
                                   .findFirst()
                                   .orElseThrow(() -> new RuntimeException("Account not found"));

        int index = accounts.indexOf(toUpdate);

        accounts.set(index, updatedAccount);

        return toUpdate;
    }
}
