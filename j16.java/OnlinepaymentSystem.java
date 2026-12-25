import java.util.Scanner;
class Payment {
    double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    void processPayment() {
        System.out.println("Processing payment...");
    }
}
class CreditCardPayment extends Payment {
    CreditCardPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("Payment Method: Credit Card");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("Credit Card payment successful!");
    }
}
class UpiPayment extends Payment {
    UpiPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("Payment Method: UPI");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("UPI payment successful!");
    }
}
class NetBankingPayment extends Payment {
    NetBankingPayment(double amount) {
        super(amount);
    }
    @Override
    void processPayment() {
        System.out.println("Payment Method: Net Banking");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("Net Banking payment successful!");
    }
}
public class OnlinePaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== ONLINE PAYMENT SYSTEM =====");
        System.out.print("Enter payment amount: Rs.");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid payment amount!");
            sc.close();
            return;
        }
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Credit Card");
        System.out.println("2. UPI");
        System.out.println("3. Net Banking");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        Payment payment;
        switch (choice) {
            case 1:
                payment = new CreditCardPayment(amount);
                break;
            case 2:
                payment = new UpiPayment(amount);
                break;
            case 3:
                payment = new NetBankingPayment(amount);
                break;
            default:
                System.out.println("Invalid payment method!");
                sc.close();
                return;
        }
        System.out.println("\n----- PAYMENT DETAILS -----");
        payment.processPayment();
        sc.close();
    }
}