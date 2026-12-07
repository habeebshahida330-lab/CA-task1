import java.util.Scanner;

public class DecimalToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive decimal number: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Invalid number.");
            sc.close();
            return;
        }
        if (n == 0) {
            System.out.println("Binary: 0");
            sc.close();
            return;
        }

        String binary = "";
        while (n > 0) {
            binary = (n % 2) + binary;
            n /= 2;
        }
        System.out.println("Binary: " + binary);
        sc.close();
    }
}
