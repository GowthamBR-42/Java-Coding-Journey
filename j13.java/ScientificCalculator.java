import java.util.Scanner;
public class ScientificCalculator {
    static double calculate(double a, double b) {
        return a + b;
    }
    static double calculate(double a) {
        return Math.sqrt(a);
    }
    static double calculate(int a, int b) {
        return a * b;
    }
    static double calculate(double a, double b, char operation) {
        switch (operation) {
            case '-':
                return a - b;
            case '/':
                if (b == 0) {
                    System.out.println("Division by zero is not allowed!");
                    return Double.NaN;
                }
                return a / b;
            case '%':
                if (b == 0) {
                    System.out.println("Modulus by zero is not allowed!");
                    return Double.NaN;
                }
                return a % b;
            case '^':
                return Math.pow(a, b);
            default:
                System.out.println("Invalid Operation!");
                return Double.NaN;
        }
    }
    static double calculate(double angle, String operation) {
        double radians = Math.toRadians(angle);
        switch (operation.toLowerCase()) {
            case "sin":
                return Math.sin(radians);
            case "cos":
                return Math.cos(radians);
            case "tan":
                return Math.tan(radians);
            default:
                System.out.println("Invalid Scientific Operation!");
                return Double.NaN;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        double a, b, result;
        System.out.println("========================================");
        System.out.println("          SCIENTIFIC CALCULATOR");
        System.out.println("========================================");
        do {
            System.out.println("\n1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Modulus");
            System.out.println("8. Sine");
            System.out.println("9. Cosine");
            System.out.println("10. Tangent");
            System.out.println("0. Exit");
            System.out.print("Enter Your Choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("Enter Two Numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = calculate(a, b);
                    System.out.println("Result: " + result);
                    break;
                case 2:
                    System.out.print("Enter Two Numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = calculate(a, b, '-');
                    System.out.println("Result: " + result);
                    break;
                case 3:
                    System.out.print("Enter Two Integer Numbers: ");
                    int x = sc.nextInt();
                    int y = sc.nextInt();
                    result = calculate(x, y);
                    System.out.println("Result: " + result);
                    break;
                case 4:
                    System.out.print("Enter Two Numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = calculate(a, b, '/');
                    if (!Double.isNaN(result))
                        System.out.println("Result: " + result);
                    break;
                case 5:
                    System.out.print("Enter a Number: ");
                    a = sc.nextDouble();
                    if (a < 0)
                        System.out.println("Square root of a negative number is not real!");
                    else
                        System.out.println("Result: " + calculate(a));
                    break;
                case 6:
                    System.out.print("Enter Base and Exponent: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = calculate(a, b, '^');
                    System.out.println("Result: " + result);
                    break;
                case 7:
                    System.out.print("Enter Two Numbers: ");
                    a = sc.nextDouble();
                    b = sc.nextDouble();
                    result = calculate(a, b, '%');
                    if (!Double.isNaN(result))
                        System.out.println("Result: " + result);
                    break;
                case 8:
                    System.out.print("Enter Angle in Degrees: ");
                    a = sc.nextDouble();
                    System.out.println("Result: " + calculate(a, "sin"));
                    break;
                case 9:
                    System.out.print("Enter Angle in Degrees: ");
                    a = sc.nextDouble();
                    System.out.println("Result: " + calculate(a, "cos"));
                    break;
                case 10:
                    System.out.print("Enter Angle in Degrees: ");
                    a = sc.nextDouble();
                    if (Math.abs(Math.cos(Math.toRadians(a))) < 1E-10)
                        System.out.println("Tangent is undefined for this angle!");
                    else
                        System.out.println("Result: " + calculate(a, "tan"));
                    break;
                case 0:
                    System.out.println("Thank You for Using Scientific Calculator!");
                    break;
                default:
                    System.out.println("Invalid Choice! Try Again.");
            }
        } while (choice != 0);
        sc.close();
    }
}