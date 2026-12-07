
import java.util.Scanner;

public class T5 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int total = 0;
        int highest = 0;

        for (int i = 1; i <= 6; i++) {

            System.out.println("Enter units for month " + i);
            int units = sc.nextInt();

            total = total + units;

            if (units > highest) {
                highest = units;
            }
        }

        double average = total / 6.0;

        System.out.println("Total Consumption: " + total);
        System.out.println("Average Consumption: " + average);
        System.out.println("Highest Consumption: " + highest);

        sc.close();
    }
}
