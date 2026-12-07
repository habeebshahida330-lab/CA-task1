import java.util.Scanner;

public class AlphabetIncreasingPattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (char c = 'A'; c < 'A' + i; c++)
                System.out.print(c);
            System.out.println();
        }
        sc.close();
    }
}
