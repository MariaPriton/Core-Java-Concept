package SealedClass;

public final class Withdrawal implements Transaction {
    private final double amount;
    public Withdrawal(double amount) { this.amount = amount; }
    public void process() {
        System.out.println("Withdrawing: " + amount);
    }
}
