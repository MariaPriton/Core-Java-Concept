package KeyWord;

public class AssertDemo {
    public static void main(String[] args) {
        double balance = 1300.0;
        double withdrawAmount = 1200.0;

        // Assert that withdrawal does not exceed balance
        assert withdrawAmount <= balance : "Withdrawal amount exceeds balance!";

        balance -= withdrawAmount;
        System.out.println("Remaining balance: " + balance);


        int marks = 105; // invalid data

        // Assert that marks are within valid range
        assert marks >= 0 && marks <= 100 : "Marks must be between 0 and 100";

        System.out.println("Student scored: " + marks);


        try {
            double balance1 = 1000.0;
            double withdrawAmount1 = 1200.0;

            assert withdrawAmount1 <= balance1 : "Withdrawal amount exceeds balance!";

            balance1 -= withdrawAmount1;
            System.out.println("Remaining balance: " + balance1);

            int marks1 = 105; // invalid data

            assert marks1>= 0 && marks1 <= 100 : "Marks must be between 0 and 100";

            System.out.println("Student scored: " + marks1);

        } catch (AssertionError e) { //This we 
            System.out.println("Assertion failed: " + e.getMessage());
        }

    }
}
