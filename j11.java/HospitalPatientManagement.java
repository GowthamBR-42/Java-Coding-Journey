import java.util.Scanner;
class Patient {
    int patientId;
    String name;
    int age;
    String disease;
    String doctorName;
    Patient(int patientId, String name, int age, String disease, String doctorName) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.disease = disease;
        this.doctorName = doctorName;
    }
    void displayDetails() {
        System.out.println("----------------------------------------");
        System.out.println("Patient ID   : " + patientId);
        System.out.println("Patient Name : " + name);
        System.out.println("Age          : " + age);
        System.out.println("Disease      : " + disease);
        System.out.println("Doctor Name  : " + doctorName);
        System.out.println("----------------------------------------");
    }
}
public class HospitalPatientManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Patient[] patients = new Patient[50];
        int count = 0, choice;
        System.out.println("========================================");
        System.out.println("       HOSPITAL PATIENT MANAGEMENT");
        System.out.println("========================================");
        do {
            System.out.println("\n1. Register Patient");
            System.out.println("2. View All Patients");
            System.out.println("3. Search Patient");
            System.out.println("4. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    if (count == patients.length) {
                        System.out.println("Patient Record Limit Reached!");
                        break;
                    }
                    System.out.print("Enter Patient ID: ");
                    int id = sc.nextInt();
                    boolean exists = false;
                    for (int i = 0; i < count; i++) {
                        if (patients[i].patientId == id) {
                            exists = true;
                            break;
                        }
                    }
                    if (exists) {
                        System.out.println("Patient ID Already Exists!");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Patient Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();
                    if (age <= 0 || age > 120) {
                        System.out.println("Invalid Age!");
                        break;
                    }
                    sc.nextLine();
                    System.out.print("Enter Disease: ");
                    String disease = sc.nextLine();
                    System.out.print("Enter Doctor Name: ");
                    String doctor = sc.nextLine();
                    patients[count] = new Patient(id, name, age, disease, doctor);
                    count++;
                    System.out.println("Patient Registered Successfully!");
                    break;
                case 2:
                    if (count == 0) {
                        System.out.println("No Patient Records Available!");
                    } else {
                        System.out.println("\n========== PATIENT RECORDS ==========");
                        for (int i = 0; i < count; i++) {
                            patients[i].displayDetails();
                        }
                    }
                    break;
                case 3:
                    System.out.print("Enter Patient ID to Search: ");
                    int searchId = sc.nextInt();
                    boolean found = false;
                    for (int i = 0; i < count; i++) {
                        if (patients[i].patientId == searchId) {
                            patients[i].displayDetails();
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("Patient Record Not Found!");
                    }
                    break;
                case 4:
                    System.out.println("Thank You for Using Hospital Management System!");
                    break;
                default:
                    System.out.println("Invalid Choice! Please Try Again.");
            }
        } while (choice != 4);
        sc.close();
    }
}