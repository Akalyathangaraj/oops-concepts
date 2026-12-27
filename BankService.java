
import java.util.List;

public class BankService {

    private FileRepository repo = new FileRepository();

    public void create(BankAccount account) {

        List<BankAccount> accounts = repo.load();

        for (BankAccount a : accounts) {
            if (a.getAccountNumber() ==
                account.getAccountNumber()) {
                System.out.println("Account already exists.");
                return;
            }
        }

        if (account.getBalance() < 0) {
            System.out.println("Invalid balance.");
            return;
        }

        accounts.add(account);
        repo.save(accounts);

        System.out.println("Account created successfully.");
    }

    public void viewAll() {

        List<BankAccount> accounts = repo.load();

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (BankAccount a : accounts) {
            System.out.println(a);
        }
    }

    public void deposit(int number, double amount) {

        List<BankAccount> accounts = repo.load();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        for (BankAccount a : accounts) {
            if (a.getAccountNumber() == number) {

                a.setBalance(a.getBalance() + amount);
                repo.save(accounts);

                System.out.println("Deposit successful.");
                System.out.println("Balance: " + a.getBalance());
                return;
            }
        }

        System.out.println("Account not found.");
    }

    public void withdraw(int number, double amount) {

        List<BankAccount> accounts = repo.load();

        if (amount <= 0) {
            System.out.println("Invalid amount.");
            return;
        }

        for (BankAccount a : accounts) {
            if (a.getAccountNumber() == number) {

                if (amount > a.getBalance()) {
                    System.out.println("Insufficient balance.");
                    return;
                }

                a.setBalance(a.getBalance() - amount);
                repo.save(accounts);

                System.out.println("Withdrawal successful.");
                System.out.println("Balance: " + a.getBalance());
                return;
            }
        }

        System.out.println("Account not found.");
    }

    public void update(int number, String name, String type) {

        List<BankAccount> accounts = repo.load();

        for (BankAccount a : accounts) {
            if (a.getAccountNumber() == number) {

                a.setAccountHolder(name);
                a.setAccountType(type);

                repo.save(accounts);

                System.out.println("Updated successfully.");
                return;
            }
        }

        System.out.println("Account not found.");
    }

    public void delete(int number) {

        List<BankAccount> accounts = repo.load();

        boolean removed = accounts.removeIf(
            a -> a.getAccountNumber() == number
        );

        if (removed) {
            repo.save(accounts);
            System.out.println("Deleted successfully.");
        } else {
            System.out.println("Account not found.");
        }
    }
}
