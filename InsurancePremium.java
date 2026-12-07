import java.util.Scanner;

public class InsurancePremium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        System.out.print("Enter vehicle type (car/bike/truck): ");
        String type = sc.nextLine().toLowerCase();
        System.out.print("Enter vehicle age: ");
        int age = sc.nextInt();
        System.out.print("Enter engine capacity (cc): ");
        int engine = sc.nextInt();

        double premium;
        switch (type) {
            case "bike": premium = 3000; break;
            case "car": premium = 6000; break;
            case "truck": premium = 10000; break;
            default:
                System.out.println("Invalid vehicle type.");
                sc.close();
                return;
        }

        if (age > 5) premium += 1500;
        if (engine > 1500) premium += 2000;
        System.out.println("Insurance premium: Rs." + premium);
        sc.close();
    }
}
