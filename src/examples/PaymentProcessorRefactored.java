package examples;

/*
  USAGE:
  
  PaymentProcessor processor =
        new PaymentProcessor(new CreditCardPayment());

  processor.process(100.0);

  processor.setStrategy(new PaypalPayment());
  processor.process(50.0);
*/

public interface PaymentStrategy {
    void pay(double amount);
}

public class CreditCardPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Processing credit card payment: " + amount);
        // credit card logic...
    }
}

public class PaypalPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Processing PayPal payment: " + amount);
        // PayPal logic...
    }
}

public class BankTransferPayment implements PaymentStrategy {
    @Override
    public void pay(double amount) {
        System.out.println("Processing bank transfer payment: " + amount);
        // bank transfer logic...
    }
}

public class PaymentProcessor {
    private PaymentStrategy strategy;

    public PaymentProcessor(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void process(double amount) {
        strategy.pay(amount);
    }
}
