import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    // I just keep one Scanner around for the whole app.
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        ExpenseManager manager = new ExpenseManager();

        // simple menu loop; nothing fancy here
        while (true) {
            printMenu();
            int choice = readInt("Pick an option (1-8): ");

            switch (choice) {
                case 1:
                    handleAddExpense(manager);
                    break;
                case 2:
                    showAllExpenses(manager);
                    break;
                case 3:
                    showExpensesByCategory(manager);
                    break;
                case 4:
                    showMonthlySummary(manager);
                    break;
                case 5:
                    createMonthlyReport(manager);
                    break;
                case 6:
                    removeExpense(manager);
                    break;
                case 7:
                    updateExpense(manager);
                    break;
                case 8:
                    System.out.println("Bye!");
                    return;
                default:
                    System.out.println("That doesn't look like a valid option.");
            }
            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("==============================");
        System.out.println("      Personal Expenses       ");
        System.out.println("==============================");
        System.out.println("1. Add expense");
        System.out.println("2. List all expenses");
        System.out.println("3. List by category");
        System.out.println("4. Monthly summary");
        System.out.println("5. Save monthly report to file");
        System.out.println("6. Delete an expense");
        System.out.println("7. Edit an expense");
        System.out.println("8. Exit");
        System.out.println("==============================");
    }

    private static void handleAddExpense(ExpenseManager manager) {
        System.out.println("--- Add expense ---");
        LocalDate date = readDate("Enter date (yyyy-MM-dd): ");
        double amount = readDouble("Amount: ");
        scanner.nextLine(); // consume newline after number
        System.out.print("Category (Food/Travel/Bills/Shopping/Others or whatever): ");
        String category = scanner.nextLine().trim();
        System.out.print("Short note (optional): ");
        String note = scanner.nextLine().trim();

        Expense e = new Expense(date, amount, category, note);
        manager.addExpense(e);
        System.out.println("Saved.");
    }

    private static void showAllExpenses(ExpenseManager manager) {
        System.out.println("--- All expenses ---");
        List<Expense> list = manager.getAllExpenses();
        if (list.isEmpty()) {
            System.out.println("Nothing recorded yet.");
            return;
        }
        printExpenses(list);
    }

    private static void showExpensesByCategory(ExpenseManager manager) {
        System.out.println("--- Filter by category ---");
        scanner.nextLine(); // consume newline left from previous read
        System.out.print("Category to filter by: ");
        String cat = scanner.nextLine().trim();
        List<Expense> list = manager.getExpensesByCategory(cat);
        if (list.isEmpty()) {
            System.out.println("No expenses found for: " + cat);
            return;
        }
        printExpenses(list);
    }

    private static void showMonthlySummary(ExpenseManager manager) {
        System.out.println("--- Monthly summary ---");
        int year = readInt("Year (e.g. 2025): ");
        int month = readInt("Month (1-12): ");
        List<Expense> list = manager.getExpensesByMonthYear(month, year);
        if (list.isEmpty()) {
            System.out.println("No expenses for that month.");
            return;
        }
        printExpenses(list);
        double total = manager.getTotalAmount(list);
        System.out.printf("Total for %d-%02d : %.2f%n", year, month, total);
    }

    private static void createMonthlyReport(ExpenseManager manager) {
        System.out.println("--- Monthly report ---");
        int year = readInt("Year (e.g. 2025): ");
        int month = readInt("Month (1-12): ");
        List<Expense> list = manager.getExpensesByMonthYear(month, year);
        if (list.isEmpty()) {
            System.out.println("Nothing to write, no expenses for that month.");
            return;
        }
        String path = ReportGenerator.generateMonthlyReport(list, month, year);
        if (path != null) {
            System.out.println("Report saved at: " + path);
        } else {
            System.out.println("Something went wrong while writing the report.");
        }
    }

    private static void removeExpense(ExpenseManager manager) {
        System.out.println("--- Delete expense ---");
        List<Expense> list = manager.getAllExpenses();
        if (list.isEmpty()) {
            System.out.println("No expenses to delete.");
            return;
        }
        printExpenses(list);
        int index = readInt("Enter number to delete (starting from 1): ") - 1;
        if (manager.deleteExpense(index)) {
            System.out.println("Removed.");
        } else {
            System.out.println("That number doesn't exist.");
        }
    }

    private static void updateExpense(ExpenseManager manager) {
        System.out.println("--- Edit expense ---");
        List<Expense> list = manager.getAllExpenses();
        if (list.isEmpty()) {
            System.out.println("No expenses to edit.");
            return;
        }
        printExpenses(list);
        int index = readInt("Enter number to edit (starting from 1): ") - 1;
        if (index < 0 || index >= list.size()) {
            System.out.println("Out of range.");
            return;
        }
        System.out.println("Enter new details.");

        LocalDate date = readDate("Enter date (yyyy-MM-dd): ");
        double amount = readDouble("Amount: ");
        scanner.nextLine(); // consume newline
        System.out.print("Category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Note: ");
        String note = scanner.nextLine().trim();

        Expense updated = new Expense(date, amount, category, note);
        if (manager.editExpense(index, updated)) {
            System.out.println("Updated.");
        } else {
            System.out.println("Didn't manage to update that one.");
        }
    }

    private static void printExpenses(List<Expense> list) {
        System.out.printf("%-4s | %-12s | %-10s | %-12s | %s%n",
                "No.", "Date", "Amount", "Category", "Note");
        System.out.println("---------------------------------------------------------------------");
        int i = 1;
        for (Expense e : list) {
            // printing the whole line from Expense#toString to avoid duplicating the format here
            System.out.printf("%-4d | %s%n", i++, e.toString());
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int val = scanner.nextInt();
                return val;
            } else {
                System.out.println("Invalid input. Please enter an integer.");
                scanner.next(); // discard
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double val = scanner.nextDouble();
                return val;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next(); // discard
            }
        }
    }

    private static LocalDate readDate(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.next();
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use yyyy-MM-dd.");
            }
        }
    }
}
