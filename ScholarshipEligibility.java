import java.util.Scanner;

public class ScholarshipEligibility {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();
        System.out.print("Enter attendance percentage: ");
        double attendance = sc.nextDouble();
        System.out.print("Enter annual family income: ");
        double income = sc.nextDouble();

        if (marks >= 75 && attendance >= 80 && income <= 300000)
            System.out.println("Eligible for scholarship.");
        else
            System.out.println("Not eligible for scholarship.");
        sc.close();
    }
}
