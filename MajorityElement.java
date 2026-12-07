import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Element " + i + ": ");
            a[i] = sc.nextInt();
        }

        int candidate = a[0], count = 1;
        for (int i = 1; i < n; i++) {
            if (count == 0) {
                candidate = a[i];
                count = 1;
            } else if (candidate == a[i]) {
                count++;
            } else {
                count--;
            }
        }

        count = 0;
        for (int x : a) if (x == candidate) count++;
        if (count > n / 2) System.out.println("Majority element: " + candidate);
        else System.out.println("No majority element exists.");
        sc.close();
    }
}
