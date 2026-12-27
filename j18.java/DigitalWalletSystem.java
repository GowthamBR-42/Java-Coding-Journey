import java.util.Scanner;
class DigitalWallet {
    private String ownerName;
    private double balance;
    DigitalWallet(String ownerName, double balance) {
        this.ownerName = ownerName;
        this.balance = balance;
    }
    public String getOwnerName() {
        return ownerName;
    }
    public double getBalance() {
        return balance;
    }
    public void addMoney(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Money added successfully!");
        } else {
            System.out.println("Invalid amount!");
        }
    }
    public void withdrawMoney(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount!");
        } else if (amount > balance) {
            System.out.println("Insufficient wallet balance!");
        } else {
            balance -= amount;
            System.out.println("Money withdrawn successfully!");
        }
    }
    public void displayDetails() {
        System.out.println("\n----- WALLET DETAILS -----");
        System.out.println("Owner Name: " + ownerName);
        System.out.printf("Available Balance: Rs.%.2f%n", balance);
    }
}
public class DigitalWalletSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== DIGITAL WALLET SYSTEM =====");
        System.out.print("Enter wallet owner's name: ");
        String name = sc.nextLine();
        DigitalWallet wallet = new DigitalWallet(name, 1000);
        int choice;
        do {
            System.out.println("\n1. Add Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter amount to add: Rs.");
                    wallet.addMoney(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Enter amount to withdraw: Rs.");
                    wallet.withdrawMoney(sc.nextDouble());
                    break;
                case 3:
                    wallet.displayDetails();
                    break;
                case 4:
                    System.out.println("Thank you for using Digital Wallet System!");
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        } while (choice != 4);
        sc.close();
    }
}