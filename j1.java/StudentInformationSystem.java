import java.util.Scanner;
public class StudentInformationSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name, department, college;
        int rollNumber, age;
        double cgpa;
        char grade;
        boolean isHosteller;
        System.out.println("======================================");
        System.out.println("       STUDENT INFORMATION SYSTEM");
        System.out.println("======================================");
        System.out.print("Enter Student Name: ");
        name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();
        System.out.print("Enter Age: ");
        age = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Department: ");
        department = sc.nextLine();
        System.out.print("Enter College Name: ");
        college = sc.nextLine();
        System.out.print("Enter CGPA: ");
        cgpa = sc.nextDouble();
        System.out.print("Enter Grade: ");
        grade = sc.next().charAt(0);
        System.out.print("Are you a Hosteller? (true/false): ");
        isHosteller = sc.nextBoolean();
        System.out.println("\n======================================");
        System.out.println("          STUDENT PROFILE");
        System.out.println("======================================");
        System.out.println("Student Name  : " + name);
        System.out.println("Roll Number   : " + rollNumber);
        System.out.println("Age           : " + age);
        System.out.println("Department    : " + department);
        System.out.println("College       : " + college);
        System.out.println("CGPA          : " + cgpa);
        System.out.println("Grade         : " + grade);
        System.out.println("Hosteller     : " + isHosteller);
        System.out.println("======================================");
        System.out.println("    STUDENT PROFILE CREATED SUCCESSFULLY!");
        System.out.println("======================================");
    }
}