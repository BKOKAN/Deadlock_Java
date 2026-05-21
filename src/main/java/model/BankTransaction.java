package model;
import jakarta.persistence.*;

@Entity
@Table(name = "transaction")
public class BankTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Account fromAccount;

    @ManyToOne
    private Account toAccount;

    private java.math.BigDecimal amount;

    public BankTransaction() {}

    public BankTransaction(Account fromAccount, Account toAccount, java.math.BigDecimal amount) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.amount = amount;
    }
}