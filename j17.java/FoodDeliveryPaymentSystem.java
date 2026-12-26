import java.util.Scanner;
class Payment {
    double amount;
    Payment(double amount) {
        this.amount = amount;
    }
    void makePayment() {
        System.out.println("Processing payment...");
    }
}
class CashPayment extends Payment {
    CashPayment(double amount) {
        super(amount);
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: Cash on Delivery");
        System.out.println("Amount to Pay: Rs." + amount);
    }
}
class UpiPayment extends Payment {
    UpiPayment(double amount) {
        super(amount);
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: UPI");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("UPI payment successful!");
    }
}
class CardPayment extends Payment {
    CardPayment(double amount) {
        super(amount);
    }
    @Override
    void makePayment() {
        System.out.println("Payment Method: Credit/Debit Card");
        System.out.println("Amount Paid: Rs." + amount);
        System.out.println("Card payment successful!");
    }
}
public class FoodDeliveryPaymentSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== FOOD DELIVERY PAYMENT SYSTEM =====");
        System.out.print("Enter food order amount: Rs.");
        double amount = sc.nextDouble();
        if (amount <= 0) {
            System.out.println("Invalid order amount!");
            sc.close();
            return;
        }
        System.out.println("\nSelect Payment Method:");
        System.out.println("1. Cash on Delivery");
        System.out.println("2. UPI");
        System.out.println("3. Credit/Debit Card");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        Payment payment;
        switch (choice) {
            case 1:
                payment = new CashPayment(amount);
                break;
            case 2:
                payment = new UpiPayment(amount);
                break;
            case 3:
                payment = new CardPayment(amount);
                break;
            default:
                System.out.println("Invalid payment choice!");
                sc.close();
                return;
        }
        System.out.println("\n----- ORDER PAYMENT DETAILS -----");
        payment.makePayment();
        sc.close();
    }
}