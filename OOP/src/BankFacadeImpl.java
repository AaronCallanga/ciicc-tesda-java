import transaction.Transaction;
import transaction.TransactionType;
import transaction.service.TransactionService;
import user.Account;
import user.service.AccountService;

import java.util.List;

public class BankFacadeImpl implements BankFacade {

    //private List<Account> accounts; coming from repo
    private final AccountService accountService;
    private final TransactionService transactionService;
    private static BankFacade bankFacade;

    public BankFacadeImpl(AccountService accountService, TransactionService transactionService) {
        this.accountService = accountService;
        this.transactionService = transactionService;
    }

    public static BankFacade getInstance(AccountService accountService, TransactionService transactionService) {
        if (bankFacade == null) {
            bankFacade = new BankFacadeImpl(accountService, transactionService);
        }
        return bankFacade;
    }


    @Override
    public void displayAllAccounts() {
        List<Account> accounts = accountService.getAccounts();
        if (accounts.isEmpty()) {
            System.out.println("No accounts found");
        } else {
            System.out.println("\n===========List of Accounts ===========");
            accounts.forEach(System.out::println);
        }
    }

    @Override
    public void createAccount(String name,
                              int age,
                              String gender,
                              String address,
                              String phone,
                              String email) {
        Account createdAccount = accountService.createAccount(name, age, gender, address, phone, email);
        System.out.println("=========== Account Created ===========");
        System.out.println(createdAccount);
    }

    @Override
    public void removeAccount(String accountNumber) {
        accountService.deleteAccount(accountNumber);
    }

    @Override
    public void updateAccount(String accountNumber,
                              String name,
                              int age,
                              String gender,
                              String address,
                              String phone,
                              String email) {
        Account updatedAccount = accountService.updateAccount(accountNumber, name, age, gender, address, phone, email);
        System.out.println("=========== Account Updated ===========");
        System.out.println(updatedAccount);
    }

    @Override
    public void displayAccountBalance(String accountNumber) {
        Account account = accountService.getAccountBalance(accountNumber);
        System.out.println("Name: " + account.getName());
        System.out.println("Email: " + account.getEmail());
        System.out.println("Account Number: " + account.getAccountNumber());
        System.out.println("Account balance: " + account.getBalance());

        //log transaction
        Transaction transaction = transactionService.addTransaction(accountNumber, TransactionType.BALANCE, account.getBalance());  // Amount display current balance here
        System.out.println("--------------------------------------------");
        displayTransactionHistory(transaction.getTransactionId());
    }

    @Override
    public void withdrawMoney(String accountNumber, double amount) {
        Account account = accountService.withdrawMoney(accountNumber, amount);
        System.out.println("=========== Account Withdrawn ===========");
        System.out.println(account);

        //log transaction
        Transaction transaction = transactionService.addTransaction(accountNumber, TransactionType.WITHDRAW, amount);
        displayTransactionHistory(transaction.getTransactionId());
    }

    @Override
    public void depositMoney(String accountNumber, double amount) {
        Account account = accountService.depositMoney(accountNumber, amount);
        System.out.println("=========== Account Deposited ===========");
        System.out.println(account);

        //log transaction
        Transaction transaction = transactionService.addTransaction(accountNumber, TransactionType.DEPOSIT, amount);
        displayTransactionHistory(transaction.getTransactionId());
    }

    @Override
    public void displayAllTransactionHistory() {
        List<Transaction> transactionList = transactionService.getAllTransactions();
        if (transactionList.isEmpty()) {
            System.out.println("No transactions found");
        } else {
            transactionList.forEach(System.out::println);
        }

    }

    @Override
    public void displayTransactionHistory(String transactionId) {
        Transaction transaction = transactionService.getTransactionById(transactionId);
        System.out.println(transaction);
    }

    @Override
    public void displayAccountTransactionHistory(String accountNumber) {
        List<Transaction> transactionList = transactionService.getTransactionsByAccountNumber(accountNumber);
        if (transactionList.isEmpty()) {
            System.out.println("No transactions found");
        } else {
            transactionList.forEach(System.out::println);
        }
    }

    @Override
    public void deleteTransactionHistory(String transactionId) {
        transactionService.deleteTransactionById(transactionId);
    }
}

// Registrar Auditing
// Optional Enrollment ( user can enroll and see avaialbale units/subject for specific x year whether first year or other year college)