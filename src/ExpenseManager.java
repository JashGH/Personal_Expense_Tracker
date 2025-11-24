import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExpenseManager {

    private final List<Expense> expenses;
    private static final String DATA_DIR = "data";
    private static final String DATA_FILE = DATA_DIR + File.separator + "expenses.txt";

    public ExpenseManager() {
        this.expenses = new ArrayList<>();
        loadFromFile();
    }

    public void addExpense(Expense expense) {
        expenses.add(expense);
        saveToFile();
    }

    public List<Expense> getAllExpenses() {
        // return a copy so callers don't mess with internal list by accident
        return new ArrayList<>(expenses);
    }

    public List<Expense> getExpensesByCategory(String category) {
        List<Expense> result = new ArrayList<>();
        for (Expense e : expenses) {
            if (e.getCategory() != null && e.getCategory().equalsIgnoreCase(category)) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Expense> getExpensesByMonthYear(int month, int year) {
        List<Expense> result = new ArrayList<>();
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                result.add(e);
            }
        }
        return result;
    }

    public double getTotalAmount(List<Expense> list) {
        double sum = 0.0;
        for (Expense e : list) {
            sum += e.getAmount();
        }
        return sum;
    }

    public boolean deleteExpense(int index) {
        if (index < 0 || index >= expenses.size()) {
            return false;
        }
        expenses.remove(index);
        saveToFile();
        return true;
    }

    public boolean editExpense(int index, Expense updated) {
        if (index < 0 || index >= expenses.size()) {
            return false;
        }
        expenses.set(index, updated);
        saveToFile();
        return true;
    }

    private void loadFromFile() {
        expenses.clear();
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        File file = new File(DATA_FILE);
        if (!file.exists()) {
            // nothing saved yet, just start empty
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                Expense e = Expense.fromDataString(line);
                if (e != null) {
                    expenses.add(e);
                }
            }
        } catch (IOException e) {
            System.out.println("Couldn't read expenses file: " + e.getMessage());
        }
    }

    private void saveToFile() {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(DATA_FILE))) {
            for (Expense e : expenses) {
                bw.write(e.toDataString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Couldn't save expenses: " + e.getMessage());
        }
    }
}
