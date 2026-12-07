import java.util.Scanner;

public class DeliveryCharge {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter order amount: ");
        double amount = sc.nextDouble();
        System.out.print("Enter delivery distance (km): ");
        double distance = sc.nextDouble();
        sc.nextLine();
        System.out.print("Are you a member (Yes/No): ");
        String member = sc.nextLine().toLowerCase();

        double charge = amount >= 1000 ? 0 : 40 + distance * 10;
        if (member.equals("yes") && amount < 1000)
            charge = charge * 0.5;

        System.out.println("Delivery charge: Rs." + charge);
        sc.close();
    }
}
