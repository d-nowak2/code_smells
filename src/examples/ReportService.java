package examples;

public class ReportService {

    public void generateMonthlyReport() {
        System.out.println("=== Monthly Report ===");
        // Duplicate header code
        System.out.println("Company: ACME Inc.");
        System.out.println("Generated: " + LocalDate.now());
        System.out.println("----------------------");

        // Monthly data...
        System.out.println("Monthly sales: 12345");

        System.out.println("----------------------");
        System.out.println("End of Monthly Report");
    }

    public void generateYearlyReport() {
        System.out.println("=== Yearly Report ===");
        // Duplicate header code
        System.out.println("Company: ACME Inc.");
        System.out.println("Generated: " + LocalDate.now());
        System.out.println("----------------------");

        // Yearly data...
        System.out.println("Yearly sales: 987654");

        System.out.println("----------------------");
        System.out.println("End of Yearly Report");
    }
}
