import java.util.Scanner;

public class RepeatedNumberPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        int digits = 0, temp = n;
        while (temp > 0) {
            digits++;
            temp /= 10;
        }

        int[] a = new int[digits];
        for (int i = digits - 1; i >= 0; i--) {
            a[i] = n % 10;
            n /= 10;
        }

        for (int i = 0; i < digits; i++) {
            for (int j = 0; j <= i; j++)
                System.out.print(a[i]);
            if (i < digits - 1) System.out.print(" ");
        }
        System.out.println();
        sc.close();
    }
}
