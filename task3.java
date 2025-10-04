import java.util.Scanner;

// Step 4: BankAccount class
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            return true;
        }
        return false;
    }

    public boolean deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            return true;
        }
        return false;
    }
}

// Step 1: ATM class
class ATM {
    private BankAccount account;
    private Scanner scanner;

    public ATM(BankAccount account) {
        this.account = account;
        this.scanner = new Scanner(System.in);
    }

    // Step 2: User interface
    public void start() {
        System.out.println("🏧 Welcome to the ATM!");
        int choice;

        do {
            System.out.println("\nChoose an option:");
            System.out.println("1. Withdraw");
            System.out.println("2. Deposit");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> withdraw();
                case 2 -> deposit();
                case 3 -> checkBalance();
                case 4 -> System.out.println("👋 Thank you for using the ATM. Goodbye!");
                default -> System.out.println("❌ Invalid choice. Please try again.");
            }
        } while (choice != 4);
    }

    // Step 3: Implement methods
    private void withdraw() {
        System.out.print("Enter amount to withdraw: ₹");
        double amount = scanner.nextDouble();

        // Step 6: Validate input
        if (account.withdraw(amount)) {
            System.out.println("✅ Withdrawal successful. New balance: ₹" + account.getBalance());
        } else {
            System.out.println("❌ Withdrawal failed. Insufficient balance or invalid amount.");
        }
    }

    private void deposit() {
        System.out.print("Enter amount to deposit: ₹");
        double amount = scanner.nextDouble();

        if (account.deposit(amount)) {
            System.out.println("✅ Deposit successful. New balance: ₹" + account.getBalance());
        } else {
            System.out.println("❌ Deposit failed. Invalid amount.");
        }
    }

    private void checkBalance() {
        System.out.println("💰 Current balance: ₹" + account.getBalance());
    }
}

// Main class to run the program
public class task3 {
    public static void main(String[] args) {
        BankAccount userAccount = new BankAccount(1000.0); // Initial balance
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
