import java.util.Scanner;
public class UsernamePasswordValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String username, password;
        boolean valid = true;
        System.out.println("==========================================");
        System.out.println("       USERNAME & PASSWORD VALIDATOR");
        System.out.println("==========================================");
        System.out.print("Enter Username: ");
        username = sc.nextLine();
        System.out.print("Enter Password: ");
        password = sc.nextLine();
        System.out.println("\n==========================================");
        System.out.println("             VALIDATION REPORT");
        System.out.println("==========================================");
        if (username.length() < 5) {
            System.out.println("Username: Must contain at least 5 characters.");
            valid = false;
        } else if (!username.matches("[a-zA-Z0-9_]+")) {
            System.out.println("Username: Only letters, numbers and underscore allowed.");
            valid = false;
        } else {
            System.out.println("Username: Valid");
        }
        if (password.length() < 8) {
            System.out.println("Password: Must contain at least 8 characters.");
            valid = false;
        } else {
            boolean hasUpper = false, hasLower = false, hasDigit = false, hasSpecial = false;
            for (int i = 0; i < password.length(); i++) {
                char ch = password.charAt(i);
                if (Character.isUpperCase(ch))
                    hasUpper = true;
                else if (Character.isLowerCase(ch))
                    hasLower = true;
                else if (Character.isDigit(ch))
                    hasDigit = true;
                else
                    hasSpecial = true;
            }
            if (!hasUpper || !hasLower || !hasDigit || !hasSpecial) {
                System.out.println("Password: Must contain uppercase, lowercase, number and special character.");
                valid = false;
            } else {
                System.out.println("Password: Strong and Valid");
            }
        }
        System.out.println("------------------------------------------");
        if (valid)
            System.out.println("ACCOUNT STATUS: VALIDATION SUCCESSFUL!");
        else
            System.out.println("ACCOUNT STATUS: VALIDATION FAILED!");
        System.out.println("==========================================");
        sc.close();
    }
}