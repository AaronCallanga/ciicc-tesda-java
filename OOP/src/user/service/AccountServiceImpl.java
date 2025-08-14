package user.service;

import user.Account;
import user.repository.AccountRepository;

import java.util.List;

public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;
    private static AccountService accountService;

    public static AccountService getInstance(AccountRepository accountRepository) {
        if (accountService == null) {
            accountService = new AccountServiceImpl(accountRepository);
        }
        return accountService;
    }

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<Account> getAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public Account getAccountByAccountNumber(String accountNumber) {
        return accountRepository.getById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
    }

    @Override
    public Account createAccount(String name, int age, String gender, String address, String phone, String email) {
        int currentId = accountRepository.getId();

        Account account = new Account.AccountBuilder()
                .setName(name)
                .setAge(age)
                .setGender(gender)
                .setAddress(address)
                .setPhone(phone)
                .setEmail(email)
                .setAccountNumber(String.valueOf(currentId))
                .build();

        return accountRepository.add(account);
    }

    @Override
    public Account updateAccount(String accountNumber, String name, int age, String gender, String address, String phone, String email) {
        Account accountToUpdate = accountRepository.getById(accountNumber)
                                                   .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

        Account updatedAccount = new Account.AccountBuilder()
                .setName(name)
                .setAge(age)
                .setGender(gender)
                .setAddress(address)
                .setPhone(phone)
                .setEmail(email)
                .build();

        // Maintain these fields
        updatedAccount.setAccountNumber(accountToUpdate.getAccountNumber());
        updatedAccount.setBalance(accountToUpdate.getBalance());
        updatedAccount.setTransactionList(accountToUpdate.getTransactionList());

        return accountRepository.update(accountNumber, updatedAccount);
    }

    @Override
    public void deleteAccount(String accountNumber) {
        accountRepository.deleteById(accountNumber);
    }

    @Override
    public Account getAccountBalance(String accountNumber) {
        Account account = accountRepository.getById(accountNumber)
                                           .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
        return account;
    }

    @Override
    public Account withdrawMoney(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = accountRepository.getById(accountNumber)
                                           .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
        if (account.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient funds");
        }
        account.setBalance(account.getBalance() - amount);
        return account;
    }

    @Override
    public Account depositMoney(String accountNumber, double amount) {
        validateAmount(amount);

        Account account = accountRepository.getById(accountNumber)
                                           .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));
        account.setBalance(account.getBalance() + amount);
        return account;
    }

    private void validateAmount(double amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Invalid amount");
        }
    }

}
