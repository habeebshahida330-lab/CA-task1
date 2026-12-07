import java.util.Scanner;

public class NumberHourglass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            for (int s = n - i; s > 0; s--) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(j);
            System.out.println();
        }

        for (int i = 2; i <= n; i++) {
            for (int s = n - i; s > 0; s--) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print(j);
            System.out.println();
        }
        sc.close();
    }
}
