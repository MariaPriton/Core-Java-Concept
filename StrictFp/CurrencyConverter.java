package StrictFp;

public strictfp class CurrencyConverter {
    private double exchangeRate;

    public CurrencyConverter(double exchangeRate) {
        this.exchangeRate = exchangeRate;
    }

    // strictfp ensures consistent floating-point math
    public strictfp double convert(double amount) {
        return amount * exchangeRate;
    }

    public static void main(String[] args) {
        CurrencyConverter usdToInr = new CurrencyConverter(83.25);
        CurrencyConverter usdToEur = new CurrencyConverter(0.92);

        double dollars = 100.0;

        System.out.println("USD to INR: " + usdToInr.convert(dollars));
        System.out.println("USD to EUR: " + usdToEur.convert(dollars));
    }
}


