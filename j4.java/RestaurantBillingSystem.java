import java.util.Scanner;
public class RestaurantBillingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice, quantity;
        double price = 0, total, discount = 0, finalAmount;
        String item = "";
        System.out.println("========================================");
        System.out.println("          RESTAURANT BILLING SYSTEM");
        System.out.println("========================================");
        System.out.println("             MENU CARD");
        System.out.println("----------------------------------------");
        System.out.println("1. Pizza       - Rs. 250");
        System.out.println("2. Burger      - Rs. 120");
        System.out.println("3. Sandwich    - Rs. 100");
        System.out.println("4. Pasta       - Rs. 180");
        System.out.println("5. Fried Rice  - Rs. 150");
        System.out.println("6. Biryani     - Rs. 200");
        System.out.println("----------------------------------------");
        System.out.print("Enter Your Choice: ");
        choice = sc.nextInt();
        switch (choice) {
            case 1:
                item = "Pizza";
                price = 250;
                break;
            case 2:
                item = "Burger";
                price = 120;
                break;
            case 3:
                item = "Sandwich";
                price = 100;
                break;
            case 4:
                item = "Pasta";
                price = 180;
                break;
            case 5:
                item = "Fried Rice";
                price = 150;
                break;
            case 6:
                item = "Biryani";
                price = 200;
                break;
            default:
                System.out.println("Invalid Menu Choice!");
                sc.close();
                return;
        }
        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();
        if (quantity <= 0) {
            System.out.println("Invalid Quantity!");
            sc.close();
            return;
        }
        total = price * quantity;
        if (total >= 1000)
            discount = total * 0.10;
        else if (total >= 500)
            discount = total * 0.05;
        finalAmount = total - discount;
        System.out.println("\n========================================");
        System.out.println("             CUSTOMER BILL");
        System.out.println("========================================");
        System.out.println("Food Item       : " + item);
        System.out.println("Quantity        : " + quantity);
        System.out.printf("Price Per Item  : Rs. %.2f%n", price);
        System.out.printf("Total Amount    : Rs. %.2f%n", total);
        System.out.printf("Discount        : Rs. %.2f%n", discount);
        System.out.println("----------------------------------------");
        System.out.printf("Final Bill      : Rs. %.2f%n", finalAmount);
        System.out.println("========================================");
        System.out.println("       THANK YOU! VISIT AGAIN!");
        System.out.println("========================================");
        sc.close();
    }
}