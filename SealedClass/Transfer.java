package SealedClass;

public final class Transfer implements Transaction {
    private final double amount;
    private final String toAccount;
    public Transfer(double amount, String toAccount) {
        this.amount = amount;
        this.toAccount = toAccount;
    }
    public void process() {
        System.out.println("Transferring: " + amount + " to " + toAccount);
    }
}
