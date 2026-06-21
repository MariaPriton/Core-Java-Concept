package PatternMatch;

sealed interface Payment permits CreditCard, PayPal, BankTransfer {}

record CreditCard(String cardNumber, String holderName) implements Payment {}
record PayPal(String email) implements Payment {}
record BankTransfer(String accountNumber) implements Payment {}

public class PaymentProcessor {
    public static void processPayment(Payment payment) {
        switch (payment) {
            case CreditCard cc ->
                    System.out.println("Processing credit card for " + cc.holderName());
            case PayPal pp ->
                    System.out.println("Processing PayPal payment from " + pp.email());
            case BankTransfer bt ->
                    System.out.println("Processing bank transfer from account " + bt.accountNumber());
        }
    }

    public static void main(String[] args) {
        Payment p1 = new CreditCard("1234-5678-9012", "Alice");
        Payment p2 = new PayPal("bob@example.com");
        Payment p3 = new BankTransfer("987654321");

        processPayment(p1);
        processPayment(p2);
        processPayment(p3);
    }
}

