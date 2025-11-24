# Personal Expense Tracker

## Problem Statement
This project is a simple console-based application to help users track their personal expenses. It allows recording daily expenses with date, amount, category, and a short note, and provides summaries and reports to better understand spending habits.

## Objectives
- Record expenses with date, amount, category, and note
- View all recorded expenses
- Filter expenses by category
- View monthly summaries
- Generate a monthly report file with category-wise totals and detailed entries

## Technologies Used
- Programming Language: Java
- Standard Libraries: `java.time`, `java.io`, `java.util`
- Data Storage: Plain text file (`data/expenses.txt`)

## Project Structure
- `src/Main.java` – Console UI and menu handling
- `src/Expense.java` – Expense model and serialization format
- `src/ExpenseManager.java` – Business logic and file persistence
- `src/ReportGenerator.java` – Monthly report generation to text files
- `data/` – Stores expense data file (`expenses.txt`)
- `reports/` – Stores generated monthly reports
- `screenshots/` – Screenshots of the application (to be added by student)
- `recordings/` – Screen recordings / demo videos (to be added by student)

## How to Run
1. Ensure you have Java (JDK) installed.
2. Compile the source files from the `src` directory:
   ```
   javac *.java
   ```
3. Run the application:
   ```
   java Main
   ```

## Notes
- The application automatically creates the `data` and `reports` directories and files if they do not exist.
- This README provides a basic overview; you should adjust wording and details to reflect your own understanding and any additional features you implemented.
