package Default;

interface PaymentProcessor {
    void processPayment(double amount);


    // Default method with implementation
    default void generateReceipt(double amount) {
        System.out.println("Receipt: Payment of $" + amount + " processed successfully.");
    }
}

class CreditCardPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card payment of $" + amount);
    }


}

class UpiPayment implements PaymentProcessor {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing UPI payment of $" + amount);
    }

    // Override default method
    @Override
    public void generateReceipt(double amount) {
        System.out.println("UPI Receipt: Paid $" + amount + " via UPI.");
    }
}

public class DefaultDemo {
    public static void main(String[] args) {
        PaymentProcessor card = new CreditCardPayment();
        card.processPayment(100.0);
        card.generateReceipt(100.0); // uses default implementation

        PaymentProcessor upi = new UpiPayment();
        upi.processPayment(200.0);
        upi.generateReceipt(200.0); // uses overridden implementation
    }
}
