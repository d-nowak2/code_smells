package examples;

public class DiscountCalculator {

    public double finalPrice(double originalPrice) {
        return applyNoDiscount(originalPrice);
    }

    private double applyNoDiscount(double price) {
        return price + 10.00;
    }
}
