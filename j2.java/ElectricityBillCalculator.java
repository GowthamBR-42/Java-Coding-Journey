import java.util.Scanner;
public class ElectricityBillCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String customerName, connectionType;
        int consumerNumber, units;
        double billAmount, fixedCharge = 50, tax, totalBill;
        System.out.println("========================================");
        System.out.println("       ELECTRICITY BILL CALCULATOR");
        System.out.println("========================================");
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
        System.out.print("Enter Consumer Number: ");
        consumerNumber = sc.nextInt();
        System.out.print("Enter Units Consumed: ");
        units = sc.nextInt();
        System.out.print("Enter Connection Type (Domestic/Commercial): ");
        connectionType = sc.next();
        if (connectionType.equalsIgnoreCase("Domestic")) {
            if (units <= 100)
                billAmount = units * 1.50;
            else if (units <= 200)
                billAmount = 100 * 1.50 + (units - 100) * 2.50;
            else if (units <= 500)
                billAmount = 100 * 1.50 + 100 * 2.50 + (units - 200) * 4.00;
            else
                billAmount = 100 * 1.50 + 100 * 2.50 + 300 * 4.00 + (units - 500) * 6.00;
        } else {
            if (units <= 100)
                billAmount = units * 3.00;
            else if (units <= 200)
                billAmount = 100 * 3.00 + (units - 100) * 4.50;
            else
                billAmount = 100 * 3.00 + 100 * 4.50 + (units - 200) * 6.00;
        }
        tax = billAmount * 0.05;
        totalBill = billAmount + fixedCharge + tax;
        System.out.println("\n========================================");
        System.out.println("             ELECTRICITY BILL");
        System.out.println("========================================");
        System.out.println("Customer Name    : " + customerName);
        System.out.println("Consumer Number  : " + consumerNumber);
        System.out.println("Connection Type  : " + connectionType);
        System.out.println("Units Consumed   : " + units);
        System.out.printf("Energy Charge    : Rs. %.2f%n", billAmount);
        System.out.printf("Fixed Charge     : Rs. %.2f%n", fixedCharge);
        System.out.printf("Tax (5%%)         : Rs. %.2f%n", tax);
        System.out.println("----------------------------------------");
        System.out.printf("Total Bill       : Rs. %.2f%n", totalBill);
        System.out.println("========================================");
        System.out.println("       BILL GENERATED SUCCESSFULLY!");
        System.out.println("========================================");
        sc.close();
    }
}