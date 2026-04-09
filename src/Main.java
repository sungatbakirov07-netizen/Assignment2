import java.util.*;

class BankAccount {
    String username;
    double balance;

    public BankAccount(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }
}

public class Main {

    static Scanner scanner = new Scanner(System.in);
    static BankAccount account = new BankAccount("Ali", 150000);
    static Stack<String> history = new Stack<>();

    public static void main(String[] args) {
        mainMenu();
    }

    //MAIN MENU
    static void mainMenu() {
        while (true) {
            System.out.println("\n1 – Bank");
            System.out.println("2 – ATM");
            System.out.println("3 – Exit");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> bankMenu();
                case 2 -> atmMenu();
                case 3 -> {
                    System.out.println("Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid!");
            }
        }
    }

    //BANK MENU
    static void bankMenu() {
        while (true) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. View Balance");
            System.out.println("4. View Last Transaction");
            System.out.println("5. Undo Last Transaction");
            System.out.println("6. Back");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> deposit();
                case 2 -> withdraw();
                case 3 -> System.out.println("Balance: " + account.balance);
                case 4 -> viewLastTransaction();
                case 5 -> undoTransaction();
                case 6 -> {
                    return;
                }
                default -> System.out.println("Invalid!");
            }
        }
    }

    //ATM MENU
    static void atmMenu() {
        while (true) {
            System.out.println("\n--- ATM MENU ---");
            System.out.println("1. Balance");
            System.out.println("2. Withdraw");
            System.out.println("3. Back");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> System.out.println("Balance: " + account.balance);
                case 2 -> withdraw();
                case 3 -> {
                    return;
                }
                default -> System.out.println("Invalid!");
            }
        }
    }

    //FUNCTIONS

    static void deposit() {
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        account.balance += amount;

        history.push("Deposit " + amount);

        System.out.println("New balance: " + account.balance);
    }

    static void withdraw() {
        System.out.print("Enter amount: ");
        double amount = scanner.nextDouble();

        if (account.balance >= amount) {
            account.balance -= amount;

            history.push("Withdraw " + amount);

            System.out.println("New balance: " + account.balance);
        } else {
            System.out.println("Not enough money!");
        }
    }

    static void viewLastTransaction() {
        if (!history.isEmpty()) {
            System.out.println("Last transaction: " + history.peek());
        } else {
            System.out.println("No transactions yet.");
        }
    }

    static void undoTransaction() {
        if (!history.isEmpty()) {
            String last = history.pop();

            if (last.startsWith("Deposit")) {
                double amount = Double.parseDouble(last.split(" ")[1]);
                account.balance -= amount;
            } else if (last.startsWith("Withdraw")) {
                double amount = Double.parseDouble(last.split(" ")[1]);
                account.balance += amount;
            }

            System.out.println("Transaction undone!");
            System.out.println("Balance: " + account.balance);
        } else {
            System.out.println("No transactions to undo.");
        }
    }
}