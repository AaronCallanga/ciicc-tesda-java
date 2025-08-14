package user.service;

import user.Account;

import java.util.List;

public interface AccountService {
    List<Account> getAccounts();
    Account getAccountByAccountNumber(String accountNumber);

    Account createAccount(String name, int age, String gender, String address, String phone, String email);
    Account updateAccount(String accountNumber, String name, int age, String gender, String address, String phone, String email);
    void deleteAccount(String accountNumber);
    Account getAccountBalance(String accountNumber);

    Account withdrawMoney(String accountNumber, double amount);
    Account depositMoney(String accountNumber, double amount);
}
