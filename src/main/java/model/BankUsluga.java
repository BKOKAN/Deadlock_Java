package model;
import java.math.BigDecimal;

import Util.HibernateUtil;
import org.hibernate.Session;
import jakarta.persistence.*;
import org.hibernate.Transaction;
import java.math.BigDecimal;

public class BankUsluga {

    public static void saveAccount(Account account) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.save(account);

        tx.commit();
        session.close();
    }


    public static void transferMoney(Account from, Account to, BigDecimal amount) {

        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        try {
            Account accFrom = session.get(Account.class, from.getId());
            Account accTo = session.get(Account.class, to.getId());

            accFrom.setBalance(accFrom.getBalance().subtract(amount));
            accTo.setBalance(accTo.getBalance().add(amount));

            session.update(accFrom);
            session.update(accTo);

            BankTransaction tr = new BankTransaction(accFrom, accTo, amount);
            session.save(tr);

            Thread.sleep(100);

            tx.commit();

        } catch (Exception e) {
            tx.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
