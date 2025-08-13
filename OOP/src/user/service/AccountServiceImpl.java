package user.service;

import transaction.Transaction;
import user.Account;
import user.repository.AccountRepository;

import javax.security.auth.login.AccountNotFoundException;
import java.util.List;

public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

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
    public Account createAccount(Account account) {
        return accountRepository.add(account);
    }

    @Override
    public Account updateAccount(String accountNumber, Account updatedAccount) {
        Account accountToUpdate = accountRepository.getById(accountNumber)
                                                   .orElseThrow(() -> new RuntimeException("Account not found: " + accountNumber));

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
}
