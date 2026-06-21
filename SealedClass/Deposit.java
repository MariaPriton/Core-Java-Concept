package SealedClass;

// Final subclasses
public final class Deposit implements Transaction {
    private final double amount;
    public Deposit(double amount) { this.amount = amount; }
    public void process() {
        System.out.println("Depositing: " + amount);
    }
}
