package user.repository;

import user.Account;
import user.Gender;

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
    public Optional<Account> getById(String accountNumber) {
        return accounts.stream()
                       .filter(account -> account.getAccountNumber().equals(accountNumber))
                       .findFirst();
    }

    @Override
    public void deleteById(String accountNumber) {
        accounts.removeIf(account -> account.getAccountNumber().equals(accountNumber));
    }

    @Override
    public List<Account> findAll() {
        return accounts;
    }

    @Override
    public Account update(Account updatedAccount) {
        Account toUpdate = accounts.stream()
                                   .filter(account -> account.getAccountNumber().equals(updatedAccount.getAccountNumber()))
                                   .findFirst()
                                   .orElseThrow(() -> new RuntimeException("Account not found"));

        toUpdate.setName(updatedAccount.getName());
        toUpdate.setAge(updatedAccount.getAge());
        toUpdate.setGender(updatedAccount.getGender());
        toUpdate.setAddress(updatedAccount.getAddress());
        toUpdate.setPhone(updatedAccount.getPhone());
        toUpdate.setEmail(updatedAccount.getEmail());

        return toUpdate;
    }
}
