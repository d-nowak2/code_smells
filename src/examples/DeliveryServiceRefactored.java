package examples;

public class Order {
    private String destinationCountry;
    private boolean express;

    public Order(String destinationCountry, boolean express) {
        this.destinationCountry = destinationCountry;
        this.express = express;
    }

    public String getDestinationCountry() {
        return destinationCountry;
    }

    public boolean isExpress() {
        return express;
    }

    public int calculateDeliveryDays() {
        if (destinationCountry.equals("US")) {
            return express ? 1 : 3;
        } else {
            return express ? 3 : 10;
        }
    }
}

public class DeliveryService {

    public int estimateDeliveryDays(Order order) {
        // Now delegation instead of envy.
        return order.calculateDeliveryDays();
    }
}
