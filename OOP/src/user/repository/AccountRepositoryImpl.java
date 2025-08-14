package user.repository;

import user.Account;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AccountRepositoryImpl implements AccountRepository {
    private static AccountRepository accountRepository;
    private List<Account> accountList = new ArrayList<>();
    private int id = 1;

    // For Singleton pattern
    public static AccountRepository getInstance() {
        if (accountRepository == null) {
            accountRepository = new AccountRepositoryImpl();
        }
        return accountRepository;
    }

    @Override
    public Account add(Account account) {
        accountList.add(account);
        return account;
    }

    @Override
    public Optional<Account> getById(String accountNumber) {
        return accountList.stream()
                       .filter(account -> account.getAccountNumber().equals(accountNumber))
                       .findFirst();
    }

    @Override
    public void deleteById(String accountNumber) {
        accountList.removeIf(account -> account.getAccountNumber().equals(accountNumber)); // try throws exception if account does not exist
    }

    @Override
    public List<Account> findAll() {
        return accountList;
    }

    @Override
    public Account update(String accountNumber, Account updatedAccount) {
        Account toUpdate = accountList.stream()
                                   .filter(account -> account.getAccountNumber().equals(accountNumber))
                                   .findFirst()
                                   .orElseThrow(() -> new RuntimeException("Account not found"));

        int index = accountList.indexOf(toUpdate);

        accountList.set(index, updatedAccount);

        return updatedAccount;
    }

    @Override
    public int getId() {      //maybe transfer it to Repositroy
        int currentId = id;
        id++;
        return currentId;
    }
}
