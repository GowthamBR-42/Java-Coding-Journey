import java.util.Scanner;
public class ATMTransactionSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pin = 1234, enteredPin, choice;
        double balance = 15000, amount;
        System.out.println("====================================");
        System.out.println("          ATM TRANSACTION SYSTEM");
        System.out.println("====================================");
        System.out.print("Enter Your PIN: ");
        enteredPin = sc.nextInt();
        if (enteredPin == pin) {
            System.out.println("\nLogin Successful!");
            System.out.println("\n1. Check Balance");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Deposit Money");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            if (choice == 1) {
                System.out.printf("Available Balance: Rs. %.2f%n", balance);
            } else if (choice == 2) {
                System.out.print("Enter Withdrawal Amount: Rs. ");
                amount = sc.nextDouble();
                if (amount <= 0) {
                    System.out.println("Invalid Amount!");
                } else if (amount > balance) {
                    System.out.println("Insufficient Balance!");
                } else {
                    balance -= amount;
                    System.out.println("Withdrawal Successful!");
                    System.out.printf("Remaining Balance: Rs. %.2f%n", balance);
                }
            } else if (choice == 3) {
                System.out.print("Enter Deposit Amount: Rs. ");
                amount = sc.nextDouble();
                if (amount > 0) {
                    balance += amount;
                    System.out.println("Deposit Successful!");
                    System.out.printf("Updated Balance: Rs. %.2f%n", balance);
                } else {
                    System.out.println("Invalid Deposit Amount!");
                }
            } else if (choice == 4) {
                System.out.println("Thank You! Visit Again.");
            } else {
                System.out.println("Invalid Choice!");
            }
        } else {
            System.out.println("Incorrect PIN! Access Denied.");
        }
        System.out.println("====================================");
        sc.close();
    }
}