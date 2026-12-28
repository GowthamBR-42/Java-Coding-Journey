import java.util.Scanner;
abstract class Ticket {
    protected String passengerName;
    protected int tickets;
    protected double price;
    Ticket(String passengerName, int tickets, double price) {
        this.passengerName = passengerName;
        this.tickets = tickets;
        this.price = price;
    }
    abstract void calculateFare();
    void displayDetails() {
        System.out.println("\n----- BOOKING DETAILS -----");
        System.out.println("Passenger Name: " + passengerName);
        System.out.println("Number of Tickets: " + tickets);
    }
}
class MovieTicket extends Ticket {
    MovieTicket(String name, int tickets) {
        super(name, tickets, 150);
    }
    @Override
    void calculateFare() {
        System.out.println("Ticket Type: Movie Ticket");
        System.out.println("Total Fare: Rs." + (tickets * price));
    }
}
class BusTicket extends Ticket {
    BusTicket(String name, int tickets) {
        super(name, tickets, 250);
    }
    @Override
    void calculateFare() {
        System.out.println("Ticket Type: Bus Ticket");
        System.out.println("Total Fare: Rs." + (tickets * price));
    }
}
class TrainTicket extends Ticket {
    TrainTicket(String name, int tickets) {
        super(name, tickets, 400);
    }
    @Override
    void calculateFare() {
        System.out.println("Ticket Type: Train Ticket");
        System.out.println("Total Fare: Rs." + (tickets * price));
    }
}
public class OnlineTicketBookingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("===== ONLINE TICKET BOOKING SYSTEM =====");
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();
        System.out.println("\nSelect Ticket Type:");
        System.out.println("1. Movie Ticket - Rs.150");
        System.out.println("2. Bus Ticket - Rs.250");
        System.out.println("3. Train Ticket - Rs.400");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        System.out.print("Enter number of tickets: ");
        int count = sc.nextInt();
        if (name.trim().isEmpty() || count <= 0) {
            System.out.println("Invalid passenger details or ticket count!");
            sc.close();
            return;
        }
        Ticket ticket;
        switch (choice) {
            case 1:
                ticket = new MovieTicket(name, count);
                break;
            case 2:
                ticket = new BusTicket(name, count);
                break;
            case 3:
                ticket = new TrainTicket(name, count);
                break;
            default:
                System.out.println("Invalid ticket type!");
                sc.close();
                return;
        }
        ticket.displayDetails();
        ticket.calculateFare();
        System.out.println("\nTicket booking completed successfully!");
        sc.close();
    }
}