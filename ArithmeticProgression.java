import java.util.Scanner;

public class ArithmeticProgression {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first term: ");
        int first = sc.nextInt();
        System.out.print("Enter common difference: ");
        int difference = sc.nextInt();
        System.out.print("Enter number of terms: ");
        int terms = sc.nextInt();

        int sum = 0;
        for (int i = 0; i < terms; i++) {
            int value = first + i * difference;
            System.out.print(value + (i < terms - 1 ? " " : ""));
            sum += value;
        }
        System.out.println("\nSum: " + sum);
        sc.close();
    }
}
