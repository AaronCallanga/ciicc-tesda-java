package user.service;

import user.Account;

import java.util.List;

public interface AccountService {
    List<Account> getAccounts();
    Account getAccountByAccountNumber(String accountNumber);

    Account createAccount(Account account);
    Account updateAccount(String accountNumber, Account account);
    void deleteAccount(String accountNumber);
}
