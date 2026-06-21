package SealedClass;

// Define a sealed class hierarchy for Payment methods
public sealed interface Payment permits CreditCardPayment, UpiPayment, CashPayment { }


/*
*
* ✅ Best Practice
Use final for most subclasses → ensures immutability of hierarchy.

Use sealed if you want to create a controlled hierarchy (e.g., DigitalPayment → permits WalletPayment, UpiPayment).

Use non-sealed only when you want flexibility for future extensions.*/

// Subclasses must be final, sealed, or non-sealed
final class CreditCardPayment implements Payment {
    private final String cardNumber;
    public CreditCardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }
    public void process() {
        System.out.println("Processing credit card payment for card: " + cardNumber);
    }
}

final class UpiPayment implements Payment {
    private final String upiId;
    public UpiPayment(String upiId) {
        this.upiId = upiId;
    }
    public void process() {
        System.out.println("Processing UPI payment for ID: " + upiId);
    }
}

final class CashPayment  implements Payment {
    public void process() {
        System.out.println("Processing cash payment.");
    }
}





