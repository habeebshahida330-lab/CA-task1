
import java.util.Scanner;

public class T4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter age:");
        int age = sc.nextInt();

        System.out.println("Enter distance:");
        int distance = sc.nextInt();

        System.out.println("Enter class (1-General, 2-Sleeper, 3-AC):");
        int choice = sc.nextInt();

        int rate = 0;

        if (choice == 1) {
            rate = 1;
        }
        else if (choice == 2) {
            rate = 2;
        }
        else if (choice == 3) {
            rate = 3;
        }
        else {
            System.out.println("Invalid class");
            sc.close();
            return;
        }

        int fare = distance * rate;

        if (age < 5) {
            fare = 0;
        }
        else if (age > 60) {
            fare = fare * 70 / 100;
        }

        System.out.println("Ticket Fare: Rs." + fare);

        sc.close();
    }
}
