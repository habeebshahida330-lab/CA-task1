import java.util.Scanner;

public class T2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter monthly salary");
        double salary=sc.nextDouble();
        System.out.println("Enter working days:");
        int workingDays=sc.nextInt();
        System.out.println("Enter attendance of employees:");
        int attendance=sc.nextInt();
        double payableSalary=(salary/workingDays)*attendance;
        System.out.println("total payable Salary:"+payableSalary);

    }
    
}
