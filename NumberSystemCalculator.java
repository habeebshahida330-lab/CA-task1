import java.util.Scanner;

public class NumberSystemCalculator {
    static String convert(int n, int base) {
        if (n == 0) return "0";
        String digits = "0123456789ABCDEF";
        String result = "";
        while (n > 0) {
            result = digits.charAt(n % base) + result;
            n /= base;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive decimal number: ");
        int n = sc.nextInt();
        if (n < 0) {
            System.out.println("Invalid number.");
        } else {
            System.out.println("Binary: " + convert(n, 2));
            System.out.println("Octal: " + convert(n, 8));
            System.out.println("Hexadecimal: " + convert(n, 16));
        }
        sc.close();
    }
}
