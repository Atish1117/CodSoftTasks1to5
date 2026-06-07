package Task3ATMInterface;

import java.util.Scanner;

public class ATM {
    private BankAccount account;
    private Scanner sc;

    public ATM(BankAccount account) {
        this.account = account;
        this.sc = new Scanner(System.in);
    }

    public void checkBalance() {
        System.out.println("Current Balance : " + String.format("%.2f", account.getBalance()));
    }

    public void deposit() {
        System.out.print("Enter amount to deposit: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount! Deposit must be greater than 0.");
        } else {
            account.deposit(amount);
            System.out.println("Deposit successful!");
            checkBalance();
        }
    }

    public void withdraw() {
        System.out.print("Enter amount to withdraw: ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid amount! Withdrawal must be greater than 0.");
        } else if (account.withdraw(amount)) {
            System.out.println("Withdrawal successful!");
            checkBalance();
        } else {
            System.out.println("Insufficient balance! Transaction failed.");
            checkBalance();
        }
    }

    public void start() {
        int choice;
        System.out.println("\n Welcome to the ATM ");

        do {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> checkBalance();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> System.out.println("Thank you for using the ATM");
                default -> System.out.println("Invalid choice! Please select 1-4.");
            }
        } while (choice != 4);
    }
}
