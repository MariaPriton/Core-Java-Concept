package SealedClass;

// Sealed interface for Transactions
public sealed interface Transaction permits Deposit, Withdrawal, Transfer {
    void process();
}

