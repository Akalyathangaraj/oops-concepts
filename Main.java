
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankService service = new BankService();

        while (true) {

            System.out.println("\n--- BANK MANAGEMENT SYSTEM ---");
            System.out.println("1. Create Account");
            System.out.println("2. View Accounts");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Update Account");
            System.out.println("6. Delete Account");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account Number: ");
                    int number = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Account Holder: ");
                    String name = sc.nextLine();

                    System.out.print("Account Type: ");
                    String type = sc.nextLine();

                    System.out.print("Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount account =
                        new BankAccount(number, name, type, balance);

                    service.create(account);
                    break;

                case 2:
                    service.viewAll();
                    break;

                case 3:
                    System.out.print("Account Number: ");
                    number = sc.nextInt();

                    System.out.print("Deposit Amount: ");
                    double deposit = sc.nextDouble();

                    service.deposit(number, deposit);
                    break;

                case 4:
                    System.out.print("Account Number: ");
                    number = sc.nextInt();

                    System.out.print("Withdraw Amount: ");
                    double withdraw = sc.nextDouble();

                    service.withdraw(number, withdraw);
                    break;

                case 5:
                    System.out.print("Account Number: ");
                    number = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Name: ");
                    name = sc.nextLine();

                    System.out.print("New Account Type: ");
                    type = sc.nextLine();

                    service.update(number, name, type);
                    break;

                case 6:
                    System.out.print("Account Number: ");
                    number = sc.nextInt();

                    service.delete(number);
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
