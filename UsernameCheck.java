import java.util.Scanner;

public class UsernameCheck {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Username: ");
        String username = sc.nextLine();

        if (username.length() < 8) {
            System.out.println("Username must be at least 8 characters long.");
        } else {

            int lower = 0;
            int upper = 0;
            int digit = 0;

            for (int i = 0; i < username.length(); i++) {
                char ch = username.charAt(i);

                if (Character.isLowerCase(ch)) {
                    lower++;
                } else if (Character.isUpperCase(ch)) {
                    upper++;
                } else if (Character.isDigit(ch)) {
                    digit++;
                }
            }

            if (lower >= 4 && upper >= 2 && digit >= 3) {
                System.out.println("Valid Username");
            } else {
                System.out.println("Invalid Username");

                if (lower < 4)
                    System.out.println("Needs at least 4 lowercase letters.");

                if (upper < 2)
                    System.out.println("Needs at least 2 uppercase letters.");

                if (digit < 3)
                    System.out.println("Needs at least 3 digits.");
            }
        }

        sc.close();
    }
 {
    
}
}
