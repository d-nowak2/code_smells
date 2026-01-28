package examples;

public class PaymentProcessor {

    public void process(String type, double amount) {
        switch (type) {
            case "CREDIT_CARD":
                System.out.println("Processing credit card payment: " + amount);
                // credit card logic...
                break;
            case "PAYPAL":
                System.out.println("Processing PayPal payment: " + amount);
                // PayPal logic...
                break;
            case "BANK_TRANSFER":
                System.out.println("Processing bank transfer: " + amount);
                // bank transfer logic...
                break;
            default:
                throw new IllegalArgumentException("Unknown payment type: " + type);
        }
    }
}
