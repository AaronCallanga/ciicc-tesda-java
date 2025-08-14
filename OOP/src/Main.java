import transaction.repository.TransactionRepository;
import transaction.repository.TransactionRepositoryImpl;
import transaction.service.TransactionService;
import transaction.service.TransactionServiceImpl;
import user.repository.AccountRepository;
import user.repository.AccountRepositoryImpl;
import user.service.AccountService;
import user.service.AccountServiceImpl;

import java.util.Scanner;

public class Main {
    // Set up
    private final static AccountRepository accountRepository = AccountRepositoryImpl.getInstance();
    private final static TransactionRepository transactionRepository = TransactionRepositoryImpl.getInstance();
    private final static AccountService accountService = AccountServiceImpl.getInstance(accountRepository);
    private final static TransactionService transactionService = TransactionServiceImpl.getInstance(transactionRepository);
    private final static BankFacade bankFacade = BankFacadeImpl.getInstance(accountService, transactionService);
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        String accountNumber;
        String transactionId;
        String name;
        int age;
        String gender;
        String address;
        String phone;
        String email;
        double amount;
        int decision = 0;
        do {
            try {
                System.out.println();
                System.out.println("=================== Bank System ================");
                System.out.println("[1] Display All Account");
                System.out.println("[2] Create Account");
                System.out.println("[3] Remove Account");
                System.out.println("[4] Update Account");
                System.out.println("[5] Display Account Balance");
                System.out.println("[6] Withdraw Money");
                System.out.println("[7] Deposit Money");
                System.out.println("[8] View All Transaction History");
                System.out.println("[9] View Transaction History");      // By transactionId
                System.out.println("[10] View Account's Transaction History");
                System.out.println("[11] Delete Transaction History");
                System.out.println("[12] Exit");
                System.out.print("Enter your choice: ");
                decision = scanner.nextInt();
                scanner.nextLine();

                switch (decision) {
                    case 1:
                        bankFacade.displayAllAccounts();
                        break;
                    case 2:
                        System.out.println("=========== Create Account ===========");
                        System.out.print("Enter name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter age: ");
                        age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter gender: ");
                        gender = scanner.nextLine();
                        System.out.print("Enter address: ");
                        address = scanner.nextLine();
                        System.out.print("Enter phone: ");
                        phone = scanner.nextLine();
                        System.out.print("Enter email: ");
                        email = scanner.nextLine();
                        bankFacade.createAccount(name, age, gender, address, phone, email);
                        break;
                    case 3:
                        System.out.println("=========== Remove Account ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        bankFacade.removeAccount(accountNumber);
                        break;
                    case 4:
                        System.out.println("=========== Update Account ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        System.out.print("Enter name: ");
                        name = scanner.nextLine();
                        System.out.print("Enter age: ");
                        age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Enter gender: ");
                        gender = scanner.nextLine();
                        System.out.print("Enter address: ");
                        address = scanner.nextLine();
                        System.out.print("Enter phone: ");
                        phone = scanner.nextLine();
                        System.out.print("Enter email: ");
                        email = scanner.nextLine();
                        bankFacade.updateAccount(accountNumber, name, age, gender, address, phone, email);
                        break;
                    case 5:
                        System.out.println("=========== Display Account Balance ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        bankFacade.displayAccountBalance(accountNumber);
                        break;
                    case 6:
                        System.out.println("=========== Withdraw Money ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        System.out.print("Enter amount to withdraw: ");
                        amount = scanner.nextDouble();
                        scanner.nextLine();
                        bankFacade.withdrawMoney(accountNumber, amount);
                        break;
                    case 7:
                        System.out.println("=========== Deposit Money ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        System.out.print("Enter amount to deposit: ");
                        amount = scanner.nextDouble();
                        scanner.nextLine();
                        bankFacade.depositMoney(accountNumber, amount);
                        break;
                    case 8:
                        System.out.println("=========== List of Transaction History ===========");
                        bankFacade.displayAllTransactionHistory();
                        break;
                    case 9:
                        System.out.println("=========== Transaction History ===========");
                        System.out.print("Enter transaction id: ");
                        transactionId = scanner.nextLine();
                        bankFacade.displayTransactionHistory(transactionId);
                        break;
                    case 10:
                        System.out.println("=========== Account's Transaction History ===========");
                        System.out.print("Enter account number: ");
                        accountNumber = scanner.nextLine();
                        bankFacade.displayAccountTransactionHistory(accountNumber);
                        break;
                    case 11:
                        System.out.println("=========== Delete Transaction History ===========");
                        System.out.print("Enter transaction id: ");
                        transactionId = scanner.nextLine();
                        bankFacade.deleteTransactionHistory(transactionId);
                        break;
                    case 12:
                        scanner.close();
                        System.out.println("Exiting...");
                        System.exit(0);
                        break;
                    default:
                        System.out.println("Invalid Input");
                        break;
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
                //e.printStackTrace();   // for debug purposes
            }
        } while(decision != 12); // 5 = exit

    }
}