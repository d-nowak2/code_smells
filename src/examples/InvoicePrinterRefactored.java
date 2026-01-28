package examples;

public class InvoicePrinterRefactored {

    public void printInvoice(Invoice invoice) {
        printHeader(invoice);

        double total = printLineItems(invoice);

        double discount = calculateDiscount(total);
        printDiscount(discount);

        double tax = calculateTax(total, discount);
        printTax(tax);

        double grandTotal = total - discount + tax;
        printTotal(grandTotal);

        printFooter();
    }

    private void printHeader(Invoice invoice) {
        System.out.println("===== INVOICE =====");
        System.out.println("Customer: " + invoice.getCustomerName());
        System.out.println("Date: " + invoice.getDate());
        System.out.println("-------------------");
    }

    private double printLineItems(Invoice invoice) {
        double total = 0.0;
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
        return total;
    }

    private double calculateDiscount(double total) {
        if (total > 100) {
            return total * 0.1;
        }
        return 0.0;
    }

    private void printDiscount(double discount) {
        if (discount > 0) {
            System.out.printf("Discount (10%%): -%.2f%n", discount);
        }
    }

    private double calculateTax(double total, double discount) {
        return (total - discount) * 0.21;
    }

    private void printTax(double tax) {
        System.out.printf("Tax (21%%): %.2f%n", tax);
    }

    private void printTotal(double total) {
        System.out.printf("TOTAL: %.2f%n", total);
    }

    private void printFooter() {
        System.out.println("===================");
    }
}

