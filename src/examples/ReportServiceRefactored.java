package examples;

public class ReportService {

    public void generateMonthlyReport() {
        printHeader("Monthly Report");

        System.out.println("Monthly sales: 12345");

        printFooter();
    }

    public void generateYearlyReport() {
        printHeader("Yearly Report");

        System.out.println("Yearly sales: 987654");

        printFooter();
    }

    private void printHeader(String title) {
        System.out.println("=== " + title + " ===");
        System.out.println("Company: ACME Inc.");
        System.out.println("Generated: " + LocalDate.now());
        System.out.println("----------------------");
    }

    private void printFooter() {
        System.out.println("----------------------");
        System.out.println("End of Report");
    }
}
