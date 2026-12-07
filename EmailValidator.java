import java.util.Scanner;

public class EmailValidator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter email: ");
        String email = sc.nextLine().trim();

        boolean valid = email.indexOf('@') > 0
                && email.indexOf('@') == email.lastIndexOf('@')
                && email.indexOf('.') > email.indexOf('@') + 1
                && email.lastIndexOf('.') < email.length() - 1
                && !email.contains(" ");

        if (valid)
            System.out.println("Valid email address.");
        else
            System.out.println("Invalid email address.");
        sc.close();
    }
}
