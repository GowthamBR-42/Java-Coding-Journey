import java.util.Scanner;
class BankingErrorManagement {
    private double balance = 5000;
    void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero!");
        }
        balance += amount;
        System.out.println("Amount deposited successfully!");
    }
    void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero!");
        }
        if (amount > balance) {
            throw new ArithmeticException("Insufficient account balance!");
        }
        balance -= amount;
        System.out.println("Amount withdrawn successfully!");
    }
    void checkBalance() {
        System.out.printf("Available Balance: Rs.%.2f%n", balance);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankingErrorManagement account = new BankingErrorManagement();
        int choice = 0;
        do {
            System.out.println("\n===== BANKING ERROR MANAGEMENT =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Check Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter deposit amount: Rs.");
                        account.deposit(sc.nextDouble());
                        break;
                    case 2:
                        System.out.print("Enter withdrawal amount: Rs.");
                        account.withdraw(sc.nextDouble());
                        break;
                    case 3:
                        account.checkBalance();
                        break;
                    case 4:
                        System.out.println("Thank you for using our banking system!");
                        break;
                    default:
                        System.out.println("Invalid menu choice!");
                }
            } catch (IllegalArgumentException | ArithmeticException e) {
                System.out.println("Banking Error: " + e.getMessage());
            } catch (java.util.InputMismatchException e) {
                System.out.println("Input Error: Please enter a valid number!");
                sc.nextLine();
                choice = 0;
            }
        } while (choice != 4);
        sc.close();
    }
}