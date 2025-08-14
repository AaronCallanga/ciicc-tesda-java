public interface BankFacade {

    void displayAllAccounts();
    void createAccount(String name, int age, String gender, String address, String phone, String email);
    void removeAccount(String accountNumber);
    void updateAccount(String accountNumber, String name, int age, String gender, String address, String phone, String email);
    void displayAccountBalance(String accountNumber);
    void withdrawMoney(String accountNumber, double amount);    // accService.withdraw then recordTransac/add
    void depositMoney(String accountNumber, double amount);
    void displayAllTransactionHistory(); //getAll
    void displayTransactionHistory(String transactionId); //getById
    void displayAccountTransactionHistory(String accountNumber);  //getByAccountNumber
    void deleteTransactionHistory(String transactionId); //deleteById
}
