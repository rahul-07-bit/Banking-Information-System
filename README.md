# Banking Information System

A clean, beginner-friendly, and modular Java console-based banking application designed to simulate essential bank transactions. This project is structured specifically to demonstrate core programming principles, making it perfect for student portfolios and internship submissions.

---

## 📌 Project Overview
The **Banking Information System** is a terminal-based application that allows users to manage a virtual bank account. It provides a simple, interactive menu interface where users can deposit funds, withdraw money safely, and check their real-time balance. The system maintains state throughout the execution session and includes robust error-handling mechanisms to ensure smooth user interactions.

## ⚠️ Problem Statement
Standard educational Java projects often lack input validation, causing applications to crash when a user inputs unexpected data (such as letters or negative values in place of monetary values). Additionally, lack of proper transaction validation can allow account balances to drop below zero unauthorized. 
This project addresses those issues by:
* Validating all input data types using `Scanner` buffer management.
* Ensuring deposits and withdrawals only accept logical, positive, non-zero values.
* Rejecting withdrawal requests that exceed the available account balance ("Insufficient Balance").

---

## 🚀 Key Features
* **Menu-Driven Interface:** A clean, easy-to-read command-line interface (CLI) to guide the user.
* **Persistent Session Balance:** Maintains and tracks the user's balance accurately across multiple actions during the program run.
* **Smart Depositing:** Adds positive values to the user's account and instantly reports the new balance.
* **Secure Withdrawals:** Prevents overdrafts by checking if the requested amount is available, displaying descriptive alerts on failure.
* **Robust Input Validation:** Utilizes safe console-parsing helpers to catch non-numeric inputs (preventing `InputMismatchException` crashes).
* **Self-documenting Codebase:** Implements clean formatting, strict naming conventions, and extensive JavaDoc comments.

---

## 🛠️ Technologies & Concepts Used
* **Language:** Java (JDK 8 or higher)
* **Core Java Paradigms:**
  * **Variables & Data Types:** `double` for currency representing fractional parts of balance and `int` for menu routing.
  * **Control Flow Loops:** `do-while` loop keeps the application active and handles repeating transactions.
  * **Conditional logic:** `if-else` blocks check for positive amounts and handle check-balance constraints.
  * **Switch Case:** Directs users efficiently to respective operational modules based on choices.
  * **Methods & Modularity:** Separates input fetching, deposit actions, and withdrawal rules into independent, reusable methods.
  * **Scanner API:** Reads system console inputs and performs token scanning.

---

## 📂 Project Directory Structure
```text
Banking Information System/
├── src/
│   └── BankingSystem.java     # Complete Java source code
└── README.md                  # Project documentation (this file)
```

---

## 💻 Installation & Usage

Follow these steps to download, compile, and run the project locally on your machine:

### Prerequisites
* Ensure you have the **Java Development Kit (JDK)** installed. You can check your version by running:
  ```bash
  java -version
  ```

### Step-by-Step Guide
1. **Clone or Download the Project:**
   Create a folder on your system and download the `src/BankingSystem.java` file and this `README.md`.
2. **Open Command Prompt / Terminal:**
   Navigate into the directory where you saved the files. For example:
   ```bash
   cd "path/to/Banking Information System"
   ```
3. **Compile the Java File:**
   Compile the source code using the Java Compiler (`javac`):
   ```bash
   javac src/BankingSystem.java
   ```
4. **Run the Application:**
   Start the compiled bytecode class:
   ```bash
   java -cp src BankingSystem
   ```

---

## 📊 Sample Execution Outputs

Below are examples of how the application looks and behaves in the terminal:

### 1. Main Menu & Initial Balance Check
```text
=================================================
      WELCOME TO BANKING INFORMATION SYSTEM      
=================================================
---------------- Main Menu ----------------
1. Deposit Money
2. Withdraw Money
3. Check Account Balance
4. Exit Application
-------------------------------------------
Enter your choice (1-4): 3

>>> Account Balance Check <<<
Your current balance is: $0.00
```

### 2. Depositing Money
```text
---------------- Main Menu ----------------
1. Deposit Money
2. Withdraw Money
3. Check Account Balance
4. Exit Application
-------------------------------------------
Enter your choice (1-4): 1

>>> Deposit Money <<<
Enter amount to deposit: $500.50
✅ Success: $500.50 has been deposited to your account.
Current Balance: $500.50
```

### 3. Withdrawing Money (Successful)
```text
---------------- Main Menu ----------------
1. Deposit Money
2. Withdraw Money
3. Check Account Balance
4. Exit Application
-------------------------------------------
Enter your choice (1-4): 2

>>> Withdraw Money <<<
Enter amount to withdraw: $200
✅ Success: $200.00 has been withdrawn from your account.
Remaining Balance: $300.50
```

### 4. Withdrawing Money (Insufficient Balance Validation)
```text
---------------- Main Menu ----------------
1. Deposit Money
2. Withdraw Money
3. Check Account Balance
4. Exit Application
-------------------------------------------
Enter your choice (1-4): 2

>>> Withdraw Money <<<
Enter amount to withdraw: $400
❌ Insufficient Balance! Transaction declined.
Your current balance is $300.50, but you tried to withdraw $400.00.
```

### 5. Input Validation Handling (Crash Prevention)
```text
---------------- Main Menu ----------------
1. Deposit Money
2. Withdraw Money
3. Check Account Balance
4. Exit Application
-------------------------------------------
Enter your choice (1-4): abc
❌ Error: Invalid input! Please enter a valid number.
Enter your choice (1-4): 1

>>> Deposit Money <<<
Enter amount to deposit: $xyz
❌ Error: Invalid amount! Please enter a numeric value.
Enter amount to deposit: $150
✅ Success: $150.00 has been deposited to your account.
Current Balance: $450.50
```

---

## 🔮 Future Enhancements
To evolve this project into a production-level enterprise application, the following features can be added in the future:
1. **User Authentication:** Require a secure username and PIN before accessing banking actions.
2. **Multiple Accounts Support:** Expand from a single-user system to support Checking, Savings, and Loan accounts.
3. **Database Integration:** Connect to a relational database (like MySQL or SQLite) using JDBC to persist data permanently across separate execution sessions.
4. **GUI Development:** Migrate from console output to a modern Graphical User Interface using JavaFX or Swing.
5. **Transaction History Log:** Generate downloadable receipts and display a statement containing details of previous deposits and withdrawals.
