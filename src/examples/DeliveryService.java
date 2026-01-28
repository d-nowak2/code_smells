package examples;

public class DeliveryService {

    public int calculateDeliveryDays(Order order) {
        // This method uses Order’s data a lot.
        if (order.getDestinationCountry().equals("US")) {
            if (order.isExpress()) {
                return 1;
            } else {
                return 3;
            }
        } else {
            if (order.isExpress()) {
                return 3;
            } else {
                return 10;
            }
        }
    }
}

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
}
