import java.util.Scanner;
class Employee {
    int employeeId;
    String employeeName;
    String department;
    double basicSalary;
    double hra, da, pf, grossSalary, netSalary;
    Employee(int employeeId, String employeeName, String department, double basicSalary) {
        this.employeeId = employeeId;
        this.employeeName = employeeName;
        this.department = department;
        this.basicSalary = basicSalary;
        calculateSalary();
    }
    void calculateSalary() {
        hra = basicSalary * 0.20;
        da = basicSalary * 0.10;
        pf = basicSalary * 0.12;
        grossSalary = basicSalary + hra + da;
        netSalary = grossSalary - pf;
    }
    void displayPayroll() {
        System.out.println("\n========================================");
        System.out.println("           EMPLOYEE PAYSLIP");
        System.out.println("========================================");
        System.out.println("Employee ID       : " + employeeId);
        System.out.println("Employee Name     : " + employeeName);
        System.out.println("Department        : " + department);
        System.out.printf("Basic Salary      : Rs. %.2f%n", basicSalary);
        System.out.printf("House Rent Allowance: Rs. %.2f%n", hra);
        System.out.printf("Dearness Allowance: Rs. %.2f%n", da);
        System.out.printf("Provident Fund    : Rs. %.2f%n", pf);
        System.out.println("----------------------------------------");
        System.out.printf("Gross Salary      : Rs. %.2f%n", grossSalary);
        System.out.printf("Net Salary        : Rs. %.2f%n", netSalary);
        System.out.println("========================================");
    }
}
public class EmployeePayrollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("========================================");
        System.out.println("          EMPLOYEE PAYROLL SYSTEM");
        System.out.println("========================================");
        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Department: ");
        String department = sc.nextLine();
        System.out.print("Enter Basic Salary: Rs. ");
        double salary = sc.nextDouble();
        if (id <= 0 || salary <= 0) {
            System.out.println("Invalid Employee Details!");
        } else {
            Employee employee = new Employee(id, name, department, salary);
            employee.displayPayroll();
            System.out.println("Payroll Generated Successfully!");
        }
        sc.close();
    }
}