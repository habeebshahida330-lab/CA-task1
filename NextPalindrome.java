import java.util.Scanner;

public class NextPalindrome {
    static boolean isPalindrome(int n) {
        int original = n, reverse = 0;
        while (n > 0) {
            reverse = reverse * 10 + n % 10;
            n /= 10;
        }
        return original == reverse;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        n++;
        while (!isPalindrome(n)) n++;
        System.out.println("Next palindrome: " + n);
        sc.close();
    }
}
