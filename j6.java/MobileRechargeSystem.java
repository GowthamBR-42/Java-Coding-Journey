import java.util.Scanner;
public class MobileRechargeSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long mobileNumber;
        int choice, rechargeCount = 0;
        double balance = 0, amount;
        char anotherRecharge;
        System.out.println("==========================================");
        System.out.println("           MOBILE RECHARGE SYSTEM");
        System.out.println("==========================================");
        System.out.print("Enter Mobile Number: ");
        mobileNumber = sc.nextLong();
        if (mobileNumber < 1000000000L || mobileNumber > 9999999999L) {
            System.out.println("Invalid Mobile Number!");
            sc.close();
            return;
        }
        int menuChoice = 1;
        while (menuChoice != 0) {
            System.out.println("\n------------- RECHARGE PLANS -------------");
            System.out.println("1. Rs. 149 - 1GB/Day - 20 Days");
            System.out.println("2. Rs. 199 - 1.5GB/Day - 28 Days");
            System.out.println("3. Rs. 299 - 2GB/Day - 28 Days");
            System.out.println("4. Rs. 399 - 2.5GB/Day - 56 Days");
            System.out.println("5. Custom Recharge");
            System.out.println("0. Exit");
            System.out.print("Enter Your Choice: ");
            menuChoice = sc.nextInt();
            switch (menuChoice) {
                case 1:
                    amount = 149;
                    break;
                case 2:
                    amount = 199;
                    break;
                case 3:
                    amount = 299;
                    break;
                case 4:
                    amount = 399;
                    break;
                case 5:
                    System.out.print("Enter Recharge Amount: Rs. ");
                    amount = sc.nextDouble();
                    if (amount < 10) {
                        System.out.println("Minimum Recharge Amount is Rs. 10!");
                        continue;
                    }
                    break;
                case 0:
                    System.out.println("Thank You for Using Our Service!");
                    continue;
                default:
                    System.out.println("Invalid Choice!");
                    continue;
            }
            balance += amount;
            rechargeCount++;
            System.out.println("\nRecharge Successful!");
            System.out.println("Mobile Number : " + mobileNumber);
            System.out.printf("Recharge Amount: Rs. %.2f%n", amount);
            System.out.printf("Total Recharge : Rs. %.2f%n", balance);
            System.out.println("Transaction ID : RECH" + (1000 + rechargeCount));
            System.out.print("Do You Want Another Recharge? (Y/N): ");
            anotherRecharge = sc.next().charAt(0);
            if (anotherRecharge == 'N' || anotherRecharge == 'n')
                menuChoice = 0;
        }
        int count = 1;
        System.out.println("\n==========================================");
        System.out.println("            RECHARGE SUMMARY");
        System.out.println("==========================================");
        do {
            if (count == 1) {
                System.out.println("Mobile Number       : " + mobileNumber);
                System.out.println("Successful Recharges: " + rechargeCount);
                System.out.printf("Total Amount        : Rs. %.2f%n", balance);
            }
            count--;
        } while (count > 0);
        System.out.println("==========================================");
        sc.close();
    }
}