# Personal Expense Tracker

## Project Title
Personal Expense Tracker

## Overview of the Project
The Personal Expense Tracker is a console-based Java application that helps users record and review their daily expenses. Users can log expenses with date, amount, category, and a short note, then view summaries and reports to understand their spending habits over time.

## Features
- Add new expenses with date, amount, category, and note
- View all recorded expenses in a tabular format
- Filter expenses by category
- View monthly summaries (total spending for a selected month and year)
- Generate monthly text reports with category-wise totals and detailed expense listings
- Persistent storage of expenses in a text file so data is preserved between runs

## Technologies / Tools Used
- Programming Language: Java
- Core Java Libraries: `java.time`, `java.io`, `java.util`
- Data Storage: Plain text file (`data/expenses.txt`)
- Build/Run: `javac` and `java` from the JDK

## Steps to Install & Run the Project
1. **Clone or download the project**
   - If using Git:
     ```bash
     git clone <your-repo-url>
     cd PersonalExpenseTracker
     ```
   - Or download the ZIP from GitHub and extract it, then open the folder in a terminal.

2. **Compile the source code**
   From the project root:
   ```bash
   cd src
   javac *.java
   ```

3. **Run the application**
   From the `src` directory after compilation:
   ```bash
   java Main
   ```

4. **Data and reports**
   - Expense data is stored in `src/data/expenses.txt`.
   - Monthly reports are generated in `src/reports/` as text files.

## Instructions for Testing
You can use the following manual test scenarios to verify the application:

1. **Add Expense Test**
   - Run the program.
   - Choose the option to add an expense.
   - Enter a valid date (e.g. `2025-11-24`), amount, category, and note.
   - Then list all expenses and verify the new entry is shown correctly.

2. **Category Filter Test**
   - Add multiple expenses with different categories.
   - Use the "List by category" option and check that only matching-category expenses are displayed.

3. **Monthly Summary Test**
   - Add expenses in different months and years.
   - Use the monthly summary option (enter year and month) and verify:
     - Only expenses for that month are listed.
     - The total amount shown matches the sum of the listed expenses.

4. **Edit and Delete Test**
   - Add at least two expenses.
   - Use the edit option to modify one expense and confirm the changes appear when listing all.
   - Use the delete option to remove an expense and confirm it no longer appears.

5. **Report Generation Test**
   - Add several expenses in the same month.
   - Generate a monthly report for that month.
   - Open the generated report file in `src/reports/` and verify:
     - Category-wise totals are correct.
     - The detailed expense list matches what the application shows.

