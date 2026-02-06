import java.util.Scanner;

public class PasswordChecker {
    public static void main(String[] args) {

        System.out.println("Hello! Welcome to our program");
        System.out.println("Enter your password");
        System.out.println("Password must be at least 8 characters long");

        Scanner sc = new Scanner(System.in);
        String password;

        do {
            password = sc.nextLine();

            if (password.length() < 8) {
                System.out.println("❌ Password too short! Try again:");
            }

        } while (password.length() < 8);

        System.out.println("✅ Password is valid!");
//        sc.close();
    }
}
