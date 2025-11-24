import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.TextStyle;
import java.util.*;

public class ReportGenerator {

    private static final String REPORT_DIR = "reports";

    public static String generateMonthlyReport(List<Expense> monthlyExpenses, int month, int year) {
        if (monthlyExpenses == null || monthlyExpenses.isEmpty()) {
            return null;
        }

        Map<String, Double> categoryTotals = new HashMap<>();
        double grandTotal = 0.0;

        for (Expense e : monthlyExpenses) {
            String cat = e.getCategory();
            categoryTotals.put(cat, categoryTotals.getOrDefault(cat, 0.0) + e.getAmount());
            grandTotal += e.getAmount();
        }

        File dir = new File(REPORT_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String monthName = monthlyExpenses.get(0).getDate().getMonth()
                .getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        String fileName = String.format("report_%d_%02d.txt", year, month);
        File reportFile = new File(dir, fileName);

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(reportFile))) {
            bw.write("Personal Expense Tracker - Monthly Report");
            bw.newLine();
            bw.write("Month: " + monthName + " " + year);
            bw.newLine();
            bw.write("==========================================");
            bw.newLine();
            bw.newLine();

            bw.write("Category-wise Summary:");
            bw.newLine();
            for (Map.Entry<String, Double> entry : categoryTotals.entrySet()) {
                bw.write(String.format("  %-15s : %.2f", entry.getKey(), entry.getValue()));
                bw.newLine();
            }

            bw.newLine();
            bw.write(String.format("Grand Total: %.2f", grandTotal));
            bw.newLine();
            bw.newLine();

            bw.write("Detailed Expenses:");
            bw.newLine();
            bw.write(String.format("%-12s | %-10s | %-12s | %s",
                    "Date", "Amount", "Category", "Note"));
            bw.newLine();
            bw.write("------------------------------------------------------------");
            bw.newLine();

            for (Expense e : monthlyExpenses) {
                bw.write(e.toString());
                bw.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing report: " + e.getMessage());
            return null;
        }

        return reportFile.getAbsolutePath();
    }
}
