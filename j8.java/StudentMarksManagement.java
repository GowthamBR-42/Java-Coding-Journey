import java.util.Scanner;
public class StudentMarksManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n, total = 0, highest = 0, lowest = 100;
        double average, percentage;
        System.out.println("==========================================");
        System.out.println("         STUDENT MARKS MANAGEMENT");
        System.out.println("==========================================");
        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Roll Number: ");
        int rollNumber = sc.nextInt();
        System.out.print("Enter Number of Subjects: ");
        n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Invalid Number of Subjects!");
            sc.close();
            return;
        }
        int[] marks = new int[n];
        String[] subjects = new String[n];
        for (int i = 0; i < n; i++) {
            sc.nextLine();
            System.out.print("Enter Subject " + (i + 1) + " Name: ");
            subjects[i] = sc.nextLine();
            System.out.print("Enter Marks in " + subjects[i] + " (0-100): ");
            marks[i] = sc.nextInt();
            if (marks[i] < 0 || marks[i] > 100) {
                System.out.println("Invalid Marks! Enter Marks Between 0 and 100.");
                sc.close();
                return;
            }
            total += marks[i];
            if (marks[i] > highest)
                highest = marks[i];
            if (marks[i] < lowest)
                lowest = marks[i];
        }
        average = (double) total / n;
        percentage = (double) total / (n * 100) * 100;
        System.out.println("\n==========================================");
        System.out.println("           STUDENT MARKS REPORT");
        System.out.println("==========================================");
        System.out.println("Student Name : " + name);
        System.out.println("Roll Number  : " + rollNumber);
        System.out.println("------------------------------------------");
        System.out.printf("%-20s %s%n", "SUBJECT", "MARKS");
        System.out.println("------------------------------------------");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-20s %d/100%n", subjects[i], marks[i]);
        }
        System.out.println("------------------------------------------");
        System.out.println("Total Marks  : " + total + "/" + (n * 100));
        System.out.printf("Average      : %.2f%n", average);
        System.out.printf("Percentage   : %.2f%%%n", percentage);
        System.out.println("Highest Mark : " + highest);
        System.out.println("Lowest Mark  : " + lowest);
        if (average >= 90)
            System.out.println("Grade        : A+");
        else if (average >= 80)
            System.out.println("Grade        : A");
        else if (average >= 70)
            System.out.println("Grade        : B");
        else if (average >= 60)
            System.out.println("Grade        : C");
        else if (average >= 50)
            System.out.println("Grade        : D");
        else
            System.out.println("Grade        : F (Fail)");
        System.out.println("==========================================");
        sc.close();
    }
}