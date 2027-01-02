import java.io.*;
import java.util.Scanner;

public class StudentRecordStorageSystem {
    static final String FILE_NAME = "students.txt";
    static Scanner sc = new Scanner(System.in);

    static void addStudent() {
        try {
            FileWriter fw = new FileWriter(FILE_NAME, true);
            BufferedWriter bw = new BufferedWriter(fw);
            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Student Department: ");
            String department = sc.nextLine();
            System.out.print("Enter Student Mark: ");
            double mark = sc.nextDouble();
            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark! Enter a value between 0 and 100.");
                bw.close();
                return;
            }
            bw.write(id + "," + name + "," + department + "," + mark);
            bw.newLine();
            bw.close();
            System.out.println("Student record saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving student record: " + e.getMessage());
        }
    }

    static void viewStudents() {
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            System.out.println("\n----- STUDENT RECORDS -----");
            boolean found = false;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length == 4) {
                    System.out.println("Student ID: " + data[0]);
                    System.out.println("Name: " + data[1]);
                    System.out.println("Department: " + data[2]);
                    System.out.println("Mark: " + data[3]);
                    System.out.println("-------------------------");
                    found = true;
                }
            }
            if (!found) {
                System.out.println("No student records found!");
            }
            br.close();
        } catch (FileNotFoundException e) {
            System.out.println("Student record file does not exist yet!");
        } catch (IOException e) {
            System.out.println("Error reading records: " + e.getMessage());
        }
    }

    static void searchStudent() {
        System.out.print("Enter Student ID to search: ");
        int searchId = sc.nextInt();
        boolean found = false;
        try {
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",", -1);
                if (data.length == 4 && data[0].equals(String.valueOf(searchId))) {
                    System.out.println("\nStudent Found!");
                    System.out.println("Student ID: " + data[0]);
                    System.out.println("Name: " + data[1]);
                    System.out.println("Department: " + data[2]);
                    System.out.println("Mark: " + data[3]);
                    found = true;
                    break;
                }
            }
            br.close();
        } catch (IOException e) {
            System.out.println("Error searching records: " + e.getMessage());
        }
        if (!found) {
            System.out.println("Student not found!");
        }
    }

    public static void main(String[] args) {
        int choice = 0;
        do {
            System.out.println("\n===== STUDENT RECORD STORAGE SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            try {
                choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        System.out.println("Thank you for using Student Record Storage System!");
                        break;
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                choice = 0;
            }
        } while (choice != 4);
        sc.close();
    }
}