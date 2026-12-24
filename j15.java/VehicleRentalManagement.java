import java.util.Scanner;
class Vehicle {
    int vehicleId;
    String brand;
    String model;
    double rentPerDay;
    Vehicle(int vehicleId, String brand, String model, double rentPerDay) {
        this.vehicleId = vehicleId;
        this.brand = brand;
        this.model = model;
        this.rentPerDay = rentPerDay;
    }
    void displayDetails() {
        System.out.println("Vehicle ID    : " + vehicleId);
        System.out.println("Brand         : " + brand);
        System.out.println("Model         : " + model);
        System.out.printf("Rent Per Day  : Rs. %.2f%n", rentPerDay);
    }
}
class Car extends Vehicle {
    int seatingCapacity;
    Car(int id, String brand, String model, double rent, int seatingCapacity) {
        super(id, brand, model, rent);
        this.seatingCapacity = seatingCapacity;
    }
    void displayDetails() {
        System.out.println("\nVehicle Type  : Car");
        super.displayDetails();
        System.out.println("Seating Capacity: " + seatingCapacity);
    }
}
class Bike extends Vehicle {
    int engineCapacity;
    Bike(int id, String brand, String model, double rent, int engineCapacity) {
        super(id, brand, model, rent);
        this.engineCapacity = engineCapacity;
    }
    void displayDetails() {
        System.out.println("\nVehicle Type  : Bike");
        super.displayDetails();
        System.out.println("Engine Capacity: " + engineCapacity + " CC");
    }
}
public class VehicleRentalManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Vehicle[] vehicles = new Vehicle[50];
        int count = 0, choice;
        System.out.println("==========================================");
        System.out.println("          VEHICLE RENTAL MANAGEMENT");
        System.out.println("==========================================");
        do {
            System.out.println("\n1. Add Car");
            System.out.println("2. Add Bike");
            System.out.println("3. View Available Vehicles");
            System.out.println("4. Calculate Rental Cost");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                case 2:
                    if (count == vehicles.length) {
                        System.out.println("Vehicle Storage Limit Reached!");
                        break;
                    }
                    System.out.print("Enter Vehicle ID: ");
                    int id = sc.nextInt();
                    boolean exists = false;
                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].vehicleId == id) {
                            exists = true;
                            break;
                        }
                    }
                    if (id <= 0 || exists) {
                        System.out.println("Invalid or Duplicate Vehicle ID!");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Brand: ");
                    String brand = sc.nextLine();
                    System.out.print("Enter Model: ");
                    String model = sc.nextLine();
                    System.out.print("Enter Rent Per Day: Rs. ");
                    double rent = sc.nextDouble();
                    if (rent <= 0 || brand.trim().isEmpty() || model.trim().isEmpty()) {
                        System.out.println("Invalid Vehicle Details!");
                        break;
                    }
                    if (choice == 1) {
                        System.out.print("Enter Seating Capacity: ");
                        int capacity = sc.nextInt();
                        if (capacity <= 0) {
                            System.out.println("Invalid Seating Capacity!");
                            break;
                        }
                        vehicles[count++] = new Car(id, brand, model, rent, capacity);
                    } else {
                        System.out.print("Enter Engine Capacity (CC): ");
                        int engine = sc.nextInt();
                        if (engine <= 0) {
                            System.out.println("Invalid Engine Capacity!");
                            break;
                        }
                        vehicles[count++] = new Bike(id, brand, model, rent, engine);
                    }
                    System.out.println("Vehicle Added Successfully!");
                    break;
                case 3:
                    if (count == 0) {
                        System.out.println("No Vehicles Available!");
                    } else {
                        System.out.println("\n========== AVAILABLE VEHICLES ==========");
                        for (int i = 0; i < count; i++) {
                            vehicles[i].displayDetails();
                            System.out.println("------------------------------------------");
                        }
                    }
                    break;
                case 4:
                    System.out.print("Enter Vehicle ID: ");
                    int searchId = sc.nextInt();
                    int days;
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (vehicles[i].vehicleId == searchId) {
                            System.out.print("Enter Rental Days: ");
                            days = sc.nextInt();
                            if (days <= 0) {
                                System.out.println("Invalid Rental Duration!");
                                found = true;
                                break;
                            }
                            double total = vehicles[i].rentPerDay * days;
                            System.out.println("\n========== RENTAL BILL ==========");
                            System.out.println("Vehicle ID    : " + searchId);
                            System.out.println("Vehicle Model : " + vehicles[i].model);
                            System.out.println("Rental Days   : " + days);
                            System.out.printf("Daily Rent    : Rs. %.2f%n", vehicles[i].rentPerDay);
                            System.out.println("----------------------------------");
                            System.out.printf("Total Amount  : Rs. %.2f%n", total);
                            System.out.println("==================================");
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        System.out.println("Vehicle Not Found!");
                    break;
                case 5:
                    System.out.println("Thank You for Using Vehicle Rental System!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        } while (choice != 5);
        sc.close();
    }
}