package Abstract;

// Abstract class
abstract class Payment {

    Payment(){
        System.out.println("Payment Constructure");
    }
    // Abstract method - must be implemented by subclasses
    public abstract void pay(double amount);

    // Concrete method - shared by all subclasses
    public void paymentDetails(double amount) {
        System.out.println("Processing payment of: $" + amount);
    }
}



// Subclass for Credit Card Payment
class CreditCardPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Credit Card.");
    }
}



// Subclass for PayPal Payment
class PayPalPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using PayPal.");
    }
}



// Subclass for Bank Transfer Payment
class BankTransferPayment extends Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid $" + amount + " using Bank Transfer.");
    }
}



// Main class to test
public class AbstractExample {
    public static void main(String[] args) {
        // Polymorphism: Abstract reference, concrete object
        Payment payment;

        payment = new CreditCardPayment();
        payment.paymentDetails(100.0);
        payment.pay(100.0);

        payment = new PayPalPayment();
        payment.paymentDetails(200.0);
        payment.pay(200.0);

        payment = new BankTransferPayment();
        payment.paymentDetails(300.0);
        payment.pay(300.0);

    }
}

