import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Scanner;

public class InventoryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> inventory = new HashMap<>();
        HashSet<Integer> productIds = new HashSet<>();
        HashMap<Integer, Integer> stock = new HashMap<>();
        int choice = 0;
        do {
            System.out.println("\n===== INVENTORY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Stock");
            System.out.println("5. Delete Product");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();
                        if (productIds.contains(id)) {
                            System.out.println("Product ID already exists!");
                            break;
                        }
                        System.out.print("Enter Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Stock Quantity: ");
                        int quantity = sc.nextInt();
                        if (quantity < 0) {
                            System.out.println("Stock cannot be negative!");
                            break;
                        }
                        inventory.put(id, name);
                        productIds.add(id);
                        stock.put(id, quantity);
                        System.out.println("Product added successfully!");
                        break;
                    case 2:
                        if (inventory.isEmpty()) {
                            System.out.println("Inventory is empty!");
                        } else {
                            System.out.println("\n----- INVENTORY DETAILS -----");
                            for (Map.Entry<Integer, String> entry : inventory.entrySet()) {
                                int productId = entry.getKey();
                                System.out.println("Product ID: " + productId);
                                System.out.println("Product Name: " + entry.getValue());
                                System.out.println("Stock Quantity: " + stock.get(productId));
                                System.out.println("-------------------------");
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Enter Product ID to search: ");
                        int searchId = sc.nextInt();
                        if (inventory.containsKey(searchId)) {
                            System.out.println("Product Name: " + inventory.get(searchId));
                            System.out.println("Stock Quantity: " + stock.get(searchId));
                        } else {
                            System.out.println("Product not found!");
                        }
                        break;
                    case 4:
                        System.out.print("Enter Product ID: ");
                        int updateId = sc.nextInt();
                        if (inventory.containsKey(updateId)) {
                            System.out.print("Enter New Stock Quantity: ");
                            int newStock = sc.nextInt();
                            if (newStock < 0) {
                                System.out.println("Stock cannot be negative!");
                            } else {
                                stock.put(updateId, newStock);
                                System.out.println("Stock updated successfully!");
                            }
                        } else {
                            System.out.println("Product not found!");
                        }
                        break;
                    case 5:
                        System.out.print("Enter Product ID to delete: ");
                        int deleteId = sc.nextInt();
                        if (inventory.containsKey(deleteId)) {
                            inventory.remove(deleteId);
                            stock.remove(deleteId);
                            productIds.remove(deleteId);
                            System.out.println("Product deleted successfully!");
                        } else {
                            System.out.println("Product not found!");
                        }
                        break;
                    case 6:
                        System.out.println("Exiting Inventory Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter the correct data type.");
                sc.nextLine();
                choice = 0;
            }
        } while (choice != 6);
        sc.close();
    }
}