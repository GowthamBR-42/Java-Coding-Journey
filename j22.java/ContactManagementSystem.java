import java.util.ArrayList;
import java.util.Scanner;
class Contact {
    private String name;
    private String phoneNumber;
    private String email;
    Contact(String name, String phoneNumber, String email) {
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }
    public String getName() {
        return name;
    }
    public void displayContact() {
        System.out.println("Name: " + name);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Email: " + email);
        System.out.println("-------------------------");
    }
}
public class ContactManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Contact> contacts = new ArrayList<>();
        int choice = 0;
        do {
            System.out.println("\n===== CONTACT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View All Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
                sc.nextLine();
                switch (choice) {
                    case 1:
                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter Phone Number: ");
                        String phone = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();
                        contacts.add(new Contact(name, phone, email));
                        System.out.println("Contact added successfully!");
                        break;
                    case 2:
                        if (contacts.isEmpty()) {
                            System.out.println("No contacts available!");
                        } else {
                            System.out.println("\n----- CONTACT LIST -----");
                            for (Contact contact : contacts) {
                                contact.displayContact();
                            }
                        }
                        break;
                    case 3:
                        System.out.print("Enter name to search: ");
                        String searchName = sc.nextLine();
                        boolean found = false;
                        for (Contact contact : contacts) {
                            if (contact.getName().equalsIgnoreCase(searchName)) {
                                contact.displayContact();
                                found = true;
                            }
                        }
                        if (!found) {
                            System.out.println("Contact not found!");
                        }
                        break;
                    case 4:
                        System.out.print("Enter name to delete: ");
                        String deleteName = sc.nextLine();
                        boolean removed = contacts.removeIf(
                            contact -> contact.getName().equalsIgnoreCase(deleteName)
                        );
                        System.out.println(removed ? "Contact deleted successfully!" : "Contact not found!");
                        break;
                    case 5:
                        System.out.println("Thank you for using Contact Management System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                choice = 0;
            }
        } while (choice != 5);
        sc.close();
    }
}