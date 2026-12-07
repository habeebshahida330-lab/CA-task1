import java.util.Scanner;

public class StrongNumbersInRange {
    static int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) result *= i;
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting number: ");
        int start = sc.nextInt();
        System.out.print("Enter ending number: ");
        int end = sc.nextInt();
        boolean found = false;

        for (int n = start; n <= end; n++) {
            int sum = 0, temp = n;
            while (temp > 0) {
                sum += factorial(temp % 10);
                temp /= 10;
            }
            if (sum == n) {
                System.out.print(n + " ");
                found = true;
            }
        }
        if (!found) System.out.print("None");
        System.out.println();
        sc.close();
    }
}
