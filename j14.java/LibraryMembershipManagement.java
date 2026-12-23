import java.util.Scanner;
class Member {
    static String libraryName = "CENTRAL PUBLIC LIBRARY";
    static int totalMembers = 0;
    int memberId;
    String memberName;
    String membershipType;
    double membershipFee;
    Member(int memberId, String memberName, String membershipType) {
        this.memberId = memberId;
        this.memberName = memberName;
        this.membershipType = membershipType;
        if (membershipType.equalsIgnoreCase("Monthly"))
            this.membershipFee = 100;
        else if (membershipType.equalsIgnoreCase("Quarterly"))
            this.membershipFee = 250;
        else
            this.membershipFee = 500;
        totalMembers++;
    }
    void displayDetails() {
        System.out.println("------------------------------------------");
        System.out.println("Library Name    : " + libraryName);
        System.out.println("Member ID       : " + this.memberId);
        System.out.println("Member Name     : " + this.memberName);
        System.out.println("Membership Type : " + this.membershipType);
        System.out.printf("Membership Fee  : Rs. %.2f%n", this.membershipFee);
        System.out.println("------------------------------------------");
    }
    static void displayTotalMembers() {
        System.out.println("Total Registered Members: " + totalMembers);
    }
}
public class LibraryMembershipManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Member[] members = new Member[100];
        int count = 0, choice;
        System.out.println("==========================================");
        System.out.println("       LIBRARY MEMBERSHIP MANAGEMENT");
        System.out.println("==========================================");
        do {
            System.out.println("\n1. Register New Member");
            System.out.println("2. View All Members");
            System.out.println("3. View Total Members");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    if (count == members.length) {
                        System.out.println("Membership Limit Reached!");
                        break;
                    }
                    System.out.print("Enter Member ID: ");
                    int id = sc.nextInt();
                    boolean exists = false;
                    for (int i = 0; i < count; i++) {
                        if (members[i].memberId == id) {
                            exists = true;
                            break;
                        }
                    }
                    if (id <= 0 || exists) {
                        System.out.println("Invalid or Duplicate Member ID!");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();
                    System.out.println("Membership Plans:");
                    System.out.println("1. Monthly    - Rs. 100");
                    System.out.println("2. Quarterly  - Rs. 250");
                    System.out.println("3. Annual     - Rs. 500");
                    System.out.print("Select Membership Plan: ");
                    int plan = sc.nextInt();
                    String type;
                    switch (plan) {
                        case 1:
                            type = "Monthly";
                            break;
                        case 2:
                            type = "Quarterly";
                            break;
                        case 3:
                            type = "Annual";
                            break;
                        default:
                            System.out.println("Invalid Membership Plan!");
                            break;
                    }
                    if (plan < 1 || plan > 3)
                        break;
                    if (name.trim().isEmpty()) {
                        System.out.println("Invalid Member Name!");
                        break;
                    }
                    members[count] = new Member(id, name, plan == 1 ? "Monthly" : plan == 2 ? "Quarterly" : "Annual");
                    count++;
                    System.out.println("Membership Registered Successfully!");
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("No Membership Records Found!");
                    } else {
                        System.out.println("\n========== LIBRARY MEMBERS ==========");
                        for (int i = 0; i < count; i++)
                            members[i].displayDetails();
                    }
                    break;
                case 3:
                    Member.displayTotalMembers();
                    break;
                case 4:
                    System.out.println("Thank You for Using Library Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        } while (choice != 4);
        sc.close();
    }
}