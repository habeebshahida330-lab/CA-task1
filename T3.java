
import java.util.Scanner;

public class T3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter account balance:");
        double balance = sc.nextDouble();

        System.out.println("Enter withdrawal amount:");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        }
        else if (amount > balance) {
            System.out.println("Insufficient balance");
        }
        else if (balance - amount < 1000) {
            System.out.println("Minimum balance of 1000 must be maintained");
        }
        else {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
            System.out.println("Remaining balance: " + balance);
        }

        sc.close();
    }
}
