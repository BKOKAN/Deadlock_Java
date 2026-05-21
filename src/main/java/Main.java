import java.math.BigDecimal;
import model.*;

public class Main {

    public static void main(String[] args) {

        Account account1 = new Account("123456", new BigDecimal(1000));
        Account account2 = new Account("789012", new BigDecimal(2000));

        BankUsluga.saveAccount(account1);
        BankUsluga.saveAccount(account2);

        Thread t1 = new Thread(() ->
                BankUsluga.transferMoney(account1, account2, new BigDecimal(500))
        );

        Thread t2 = new Thread(() ->
                BankUsluga.transferMoney(account2, account1, new BigDecimal(300))
        );

        t1.start();
        t2.start();
    }
}