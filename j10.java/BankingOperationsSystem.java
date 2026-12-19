import java.util.Scanner;
public class BankingOperationsSystem {
    static Scanner sc = new Scanner(System.in);
    static String accountHolder;
    static long accountNumber;
    static double balance = 10000;
    public static void displayAccount() {
        System.out.println("========================================");
        System.out.println("           ACCOUNT DETAILS");
        System.out.println("========================================");
        System.out.println("Account Holder : " + accountHolder);
        System.out.println("Account Number : " + accountNumber);
        System.out.printf("Current Balance: Rs. %.2f%n", balance);
    }
    public static void deposit() {
        System.out.print("Enter Deposit Amount: Rs. ");
        double amount = sc.nextDouble();
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount Deposited Successfully!");
            System.out.printf("Updated Balance: Rs. %.2f%n", balance);
        } else {
            System.out.println("Invalid Deposit Amount!");
        }
    }
    public static void withdraw() {
        System.out.print("Enter Withdrawal Amount: Rs. ");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawal Successful!");
            System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
        }
    }
    public static void checkBalance() {
        System.out.printf("Available Balance: Rs. %.2f%n", balance);
    }
    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("         BANKING OPERATIONS SYSTEM");
        System.out.println("========================================");
        System.out.print("Enter Account Holder Name: ");
        accountHolder = sc.nextLine();
        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextLong();
        int choice;
        do {
            System.out.println("\n--------------- MAIN MENU ---------------");
            System.out.println("1. Display Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    displayAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Thank You for Banking With Us!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        } while (choice != 5);
        System.out.println("========================================");
        sc.close();
    }
}