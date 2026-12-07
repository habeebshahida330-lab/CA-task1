import java.util.Scanner;

public class NumberToWords {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a three-digit number: ");
        int n = sc.nextInt();
        if (n < 100 || n > 999) {
            System.out.println("Invalid number.");
            sc.close();
            return;
        }

        String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine"};
        String[] teens = {"Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen"};
        String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"};

        String result = ones[n / 100] + " Hundred";
        int r = n % 100;
        if (r >= 10 && r < 20) result += " " + teens[r - 10];
        else if (r >= 20) {
            result += " " + tens[r / 10];
            if (r % 10 != 0) result += " " + ones[r % 10];
        } else if (r > 0) result += " " + ones[r];

        System.out.println(result);
        sc.close();
    }
}
