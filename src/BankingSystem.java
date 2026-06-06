import java.util.Scanner;

/**
 * ---------------------------------------------------------------------------
 * Project Name: Banking Information System
 * Author: Internship Candidate / Student
 * Version: 1.0
 * Description: A core Java console application to simulate banking transactions
 *              such as deposits, withdrawals, and checking account balances.
 * ---------------------------------------------------------------------------
 */
public class BankingSystem {

    // Account balance variable maintained throughout the session.
    // Initialized to $0.0.
    private static double balance = 0.0;
    
    // Scanner object to capture standard console inputs.
    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Entry point of the Banking Information System application.
     * Manages the execution loop and choice routing.
     */
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("      WELCOME TO BANKING INFORMATION SYSTEM      ");
        System.out.println("=================================================");
        
        int choice;
        
        // Loop to keep the application running until the user selects choice 4 (Exit)
        do {
            showMenu();
            choice = getValidIntegerInput("Enter your choice (1-4): ");
            System.out.println(); // Blank line for better readability
            
            switch (choice) {
                case 1:
                    handleDeposit();
                    break;
                case 2:
                    handleWithdraw();
                    break;
                case 3:
                    checkBalance();
                    break;
                case 4:
                    System.out.println("=================================================");
                    System.out.println("   Thank you for using Banking Information System!  ");
                    System.out.println("                 Have a great day!               ");
                    System.out.println("=================================================");
                    break;
                default:
                    System.out.println("❌ Invalid choice! Please select a valid option (1-4).");
            }
            System.out.println(); // Blank line for spacing between transactions
        } while (choice != 4);
        
        // Close the scanner resource to prevent resource leaks
        scanner.close();
    }

    /**
     * Displays the menu options to the user.
     */
    private static void showMenu() {
        System.out.println("---------------- Main Menu ----------------");
        System.out.println("1. Deposit Money");
        System.out.println("2. Withdraw Money");
        System.out.println("3. Check Account Balance");
        System.out.println("4. Exit Application");
        System.out.println("-------------------------------------------");
    }

    /**
     * Handles the deposit workflow including prompting and validating the input amount.
     */
    private static void handleDeposit() {
        System.out.println(">>> Deposit Money <<<");
        double amount = getValidDoubleInput("Enter amount to deposit: $");
        
        // Validation: Deposit amount must be positive and non-zero
        if (amount <= 0) {
            System.out.println("❌ Invalid Amount! Deposit amount must be greater than zero.");
        } else {
            deposit(amount);
        }
    }

    /**
     * Adds the deposit amount to the current balance and outputs a success message.
     * 
     * @param amount The value to deposit (must be validated positive).
     */
    private static void deposit(double amount) {
        balance += amount;
        System.out.printf("✅ Success: $%.2f has been deposited to your account.\n", amount);
        System.out.printf("Current Balance: $%.2f\n", balance);
    }

    /**
     * Handles the withdrawal workflow including prompting, validating, and checking funds.
     */
    private static void handleWithdraw() {
        System.out.println(">>> Withdraw Money <<<");
        double amount = getValidDoubleInput("Enter amount to withdraw: $");
        
        // Validation: Withdrawal amount must be positive and non-zero
        if (amount <= 0) {
            System.out.println("❌ Invalid Amount! Withdrawal amount must be greater than zero.");
        } 
        // Validation: Account must have sufficient funds
        else if (amount > balance) {
            System.out.println("❌ Insufficient Balance! Transaction declined.");
            System.out.printf("Your current balance is $%.2f, but you tried to withdraw $%.2f.\n", balance, amount);
        } 
        else {
            withdraw(amount);
        }
    }

    /**
     * Deducts the withdrawal amount from the balance and outputs a success message.
     * 
     * @param amount The value to withdraw (must be validated and checked against balance).
     */
    private static void withdraw(double amount) {
        balance -= amount;
        System.out.printf("✅ Success: $%.2f has been withdrawn from your account.\n", amount);
        System.out.printf("Remaining Balance: $%.2f\n", balance);
    }

    /**
     * Prints the current account balance formatted to two decimal places.
     */
    private static void checkBalance() {
        System.out.println(">>> Account Balance Check <<<");
        System.out.printf("Your current balance is: $%.2f\n", balance);
    }

    /**
     * Helper method to get a valid integer input from the console.
     * Prevents program crashing if the user enters letters or symbols.
     * 
     * @param prompt The string prompt to display to the user.
     * @return A valid integer choice.
     */
    private static int getValidIntegerInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine(); // Clear the newline buffer
                return value;
            } else {
                System.out.println("❌ Error: Invalid input! Please enter a valid number.");
                scanner.next(); // Clear the invalid input from scanner buffer
            }
        }
    }

    /**
     * Helper method to get a valid double input representing money from the console.
     * Prevents program crashing if the user enters letters or symbols.
     * 
     * @param prompt The string prompt to display to the user.
     * @return A valid double value.
     */
    private static double getValidDoubleInput(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine(); // Clear the newline buffer
                return value;
            } else {
                System.out.println("❌ Error: Invalid amount! Please enter a numeric value.");
                scanner.next(); // Clear the invalid input from scanner buffer
            }
        }
    }
}
