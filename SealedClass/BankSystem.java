package SealedClass;

public class BankSystem {
    public static void main(String[] args) {
        Transaction t1 = new Deposit(5000);
        Transaction t2 = new Withdrawal(2000);
        Transaction t3 = new Transfer(1500, "ACC12345");

        processTransaction(t1);
        processTransaction(t2);
        processTransaction(t3);
    }

    static void processTransaction(Transaction tx) {
        // Pattern matching ensures all cases are covered
        if (tx instanceof Deposit d) {
            d.process();
        } else if (tx instanceof Withdrawal w) {
            w.process();
        } else if (tx instanceof Transfer tr) {
            tr.process();
        }
    }
}

