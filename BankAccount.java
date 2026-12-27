
import java.io.Serializable;

public class BankAccount implements Serializable {

    private int accountNumber;
    private String accountHolder;
    private String accountType;
    private double balance;

    public BankAccount() {
    }

    public BankAccount(int accountNumber, String accountHolder,
                       String accountType, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.accountType = accountType;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public String getAccountType() {
        return accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String toString() {
        return "Account Number: " + accountNumber
                + "\nAccount Holder: " + accountHolder
                + "\nAccount Type: " + accountType
                + "\nBalance: " + balance;
    }
}
