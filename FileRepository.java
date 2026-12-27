
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileRepository {

    private final File myFile = new File("bank-accounts.dat");

    public void save(List<BankAccount> accounts) {

        try {
            ObjectOutputStream oos =
                new ObjectOutputStream(
                    new FileOutputStream(myFile));

            oos.writeObject(accounts);
            oos.close();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public List<BankAccount> load() {

        if (!myFile.exists()) {
            return new ArrayList<>();
        }

        try {
            ObjectInputStream ois =
                new ObjectInputStream(
                    new FileInputStream(myFile));

            List<BankAccount> accounts =
                (List<BankAccount>) ois.readObject();

            ois.close();
            return accounts;

        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ArrayList<>();
        }
    }
}
