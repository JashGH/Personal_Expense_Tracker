import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Expense {

    private LocalDate date;
    private double amount;
    private String category;
    private String note;

    // kept as string just so the file format is easy to read by hand
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public Expense(LocalDate date, double amount, String category, String note) {
        this.date = date;
        this.amount = amount;
        this.category = category;
        this.note = note;
    }

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public String getNote() {
        return note;
    }

    // crude pipe-separated format; good enough for this toy app
    public String toDataString() {
        String safeNote = note == null ? "" : note.replace("|", " ");
        String safeCategory = category == null ? "" : category.replace("|", " ");
        return date.format(FORMATTER) + "|" + amount + "|" + safeCategory + "|" + safeNote;
    }

    public static Expense fromDataString(String line) {
        String[] parts = line.split("\\|", 4);
        if (parts.length < 4) {
            return null;
        }
        LocalDate date = LocalDate.parse(parts[0], FORMATTER);
        double amount = Double.parseDouble(parts[1]);
        String category = parts[2];
        String note = parts[3];
        return new Expense(date, amount, category, note);
    }

    @Override
    public String toString() {
        return String.format("%-12s | %-10.2f | %-12s | %s",
                date.toString(), amount, category, note == null ? "" : note);
    }
}
