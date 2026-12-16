import java.util.Scanner;
public class CinemaSeatBookingLayout {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int rows = 5, seats = 6, choice, booked = 0;
        int[][] cinema = new int[rows][seats];
        double ticketPrice = 150, totalAmount = 0;
        String customerName;
        System.out.println("==========================================");
        System.out.println("          CINEMA SEAT BOOKING SYSTEM");
        System.out.println("==========================================");
        System.out.print("Enter Customer Name: ");
        customerName = sc.nextLine();
        int option;
        do {
            System.out.println("\n--------------- CINEMA SCREEN ---------------");
            for (int i = 0; i < rows; i++) {
                System.out.print("Row " + (i + 1) + " : ");
                for (int j = 0; j < seats; j++) {
                    if (cinema[i][j] == 0)
                        System.out.print("[ " + (i + 1) + "-" + (j + 1) + " ] ");
                    else
                        System.out.print("[ BOOKED ] ");
                }
                System.out.println();
            }
            System.out.println("----------------------------------------------");
            System.out.println("1. Book a Seat");
            System.out.println("2. View Available Seats");
            System.out.println("3. View Booking Summary");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.print("Enter Row Number (1-5): ");
                    int row = sc.nextInt();
                    System.out.print("Enter Seat Number (1-6): ");
                    int seat = sc.nextInt();
                    if (row < 1 || row > rows || seat < 1 || seat > seats) {
                        System.out.println("Invalid Seat Selection!");
                    } else if (cinema[row - 1][seat - 1] == 1) {
                        System.out.println("Sorry! This Seat is Already Booked.");
                    } else {
                        cinema[row - 1][seat - 1] = 1;
                        booked++;
                        totalAmount += ticketPrice;
                        System.out.println("Seat Booked Successfully!");
                        System.out.println("Seat Number: " + row + "-" + seat);
                        System.out.println("Ticket Price: Rs. " + ticketPrice);
                    }
                    break;
                case 2:
                    int available = 0;
                    for (int i = 0; i < rows; i++) {
                        for (int j = 0; j < seats; j++) {
                            if (cinema[i][j] == 0)
                                available++;
                        }
                    }
                    System.out.println("Available Seats: " + available);
                    break;
                case 3:
                    System.out.println("\n========== BOOKING SUMMARY ==========");
                    System.out.println("Customer Name : " + customerName);
                    System.out.println("Seats Booked  : " + booked);
                    System.out.printf("Total Amount  : Rs. %.2f%n", totalAmount);
                    System.out.println("=====================================");
                    break;
                case 4:
                    System.out.println("Thank You! Enjoy Your Movie.");
                    break;
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        } while (option != 4);
        sc.close();
    }
}