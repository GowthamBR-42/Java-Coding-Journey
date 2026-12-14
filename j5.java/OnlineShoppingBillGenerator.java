import java.util.Scanner;
public class OnlineShoppingBillGenerator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, quantity;
        String product;
        double price, total = 0, discount, finalAmount;
        System.out.println("==========================================");
        System.out.println("       ONLINE SHOPPING BILL GENERATOR");
        System.out.println("==========================================");
        System.out.print("Enter Number of Products: ");
        n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid Product Count!");
            sc.close();
            return;
        }
        for (int i = 1; i <= n; i++) {
            System.out.println("\nProduct " + i);
            System.out.print("Enter Product Name: ");
            product = sc.next();
            System.out.print("Enter Product Price: Rs. ");
            price = sc.nextDouble();
            System.out.print("Enter Quantity: ");
            quantity = sc.nextInt();
            if (price <= 0 || quantity <= 0) {
                System.out.println("Invalid Product Details!");
                sc.close();
                return;
            }
            total += price * quantity;
        }
        if (total >= 5000)
            discount = total * 0.15;
        else if (total >= 2000)
            discount = total * 0.10;
        else
            discount = 0;
        finalAmount = total - discount;
        System.out.println("\n==========================================");
        System.out.println("              SHOPPING BILL");
        System.out.println("==========================================");
        System.out.printf("Total Amount    : Rs. %.2f%n", total);
        System.out.printf("Discount        : Rs. %.2f%n", discount);
        System.out.println("------------------------------------------");
        System.out.printf("Final Amount    : Rs. %.2f%n", finalAmount);
        System.out.println("==========================================");
        System.out.println("       THANK YOU FOR SHOPPING!");
        System.out.println("==========================================");
        sc.close();
    }
}