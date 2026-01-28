package examples;

public class InvoicePrinter {

    public void printInvoice(Invoice invoice) {
        System.out.println("===== INVOICE =====");
        System.out.println("Customer: " + invoice.getCustomerName());
        System.out.println("Date: " + invoice.getDate());
        System.out.println("-------------------");

        double total = 0.0;

        // Loop items and print
        for (LineItem item : invoice.getItems()) {
            double itemTotal = item.getQuantity() * item.getUnitPrice();
            total += itemTotal;
            System.out.printf("%-20s %5d x %.2f = %.2f%n",
                              item.getDescription(),
                              item.getQuantity(),
                              item.getUnitPrice(),
                              itemTotal);
        }

        System.out.println("-------------------");

        // Apply discount if total > 100
        double discount = 0.0;
        if (total > 100) {
            discount = total * 0.1;
            System.out.printf("Discount (10%%): -%.2f%n", discount);
        }

        double tax = (total - discount) * 0.21;
        System.out.printf("Tax (21%%): %.2f%n", tax);

        double grandTotal = total - discount + tax;
        System.out.printf("TOTAL: %.2f%n", grandTotal);
        System.out.println("===================");
    }
}
