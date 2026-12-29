import java.util.Scanner;
interface SmartDevice {
    void turnOn();
    void turnOff();
    void displayStatus();
}
class SmartLight implements SmartDevice {
    private boolean status = false;
    public void turnOn() {
        status = true;
        System.out.println("Smart Light turned ON.");
    }
    public void turnOff() {
        status = false;
        System.out.println("Smart Light turned OFF.");
    }
    public void displayStatus() {
        System.out.println("Smart Light: " + (status ? "ON" : "OFF"));
    }
}
class SmartFan implements SmartDevice {
    private boolean status = false;
    public void turnOn() {
        status = true;
        System.out.println("Smart Fan turned ON.");
    }
    public void turnOff() {
        status = false;
        System.out.println("Smart Fan turned OFF.");
    }
    public void displayStatus() {
        System.out.println("Smart Fan: " + (status ? "ON" : "OFF"));
    }
}
class SmartAC implements SmartDevice {
    private boolean status = false;
    public void turnOn() {
        status = true;
        System.out.println("Smart AC turned ON.");
    }
    public void turnOff() {
        status = false;
        System.out.println("Smart AC turned OFF.");
    }
    public void displayStatus() {
        System.out.println("Smart AC: " + (status ? "ON" : "OFF"));
    }
}
public class SmartHomeAutomationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SmartDevice[] devices = {
            new SmartLight(),
            new SmartFan(),
            new SmartAC()
        };
        int choice, device;
        do {
            System.out.println("\n===== SMART HOME AUTOMATION SYSTEM =====");
            System.out.println("1. Smart Light");
            System.out.println("2. Smart Fan");
            System.out.println("3. Smart AC");
            System.out.println("4. View All Device Status");
            System.out.println("5. Exit");
            System.out.print("Select Device: ");
            choice = sc.nextInt();
            if (choice >= 1 && choice <= 3) {
                device = choice - 1;
                System.out.println("1. Turn ON");
                System.out.println("2. Turn OFF");
                System.out.print("Enter operation: ");
                int operation = sc.nextInt();
                if (operation == 1) {
                    devices[device].turnOn();
                } else if (operation == 2) {
                    devices[device].turnOff();
                } else {
                    System.out.println("Invalid operation!");
                }
            } else if (choice == 4) {
                System.out.println("\n----- DEVICE STATUS -----");
                for (SmartDevice d : devices) {
                    d.displayStatus();
                }
            } else if (choice == 5) {
                System.out.println("Smart Home System Closed.");
            } else {
                System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
        sc.close();
    }
}