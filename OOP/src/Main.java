import transaction.Transaction;
import user.Account;

public class Main {
    public static void main(String[] args) {
        Account account = new Account.AccountBuilder()
                .setAge(1)
                .build();

    }
}