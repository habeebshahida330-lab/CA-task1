import java.util.Scanner;

public class  T1{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
       
        
        double subtotal=0;
        for(int i=1;i<=5;i++){

            System.out.println("enter quantity of 5 products:");
            int quantity=sc.nextInt();
            System.out.println("Enter prices of 5 products:");
            double prices=sc.nextDouble();

             subtotal=subtotal+(prices*quantity);
           
        }
        if(subtotal>3000){
            System.out.println("Discount available");
        }else{
            System.out.println("no Discount");
        }
        
        double gst=subtotal*0.18;
        double discount=subtotal*0.05;

        double finalBill = subtotal + gst - discount;

        System.out.println("\n------Final Bill-------\n");
        System.out.println("Subtotal:"+subtotal);
        System.out.println("Gst(18):"+gst);
        System.out.println("discount(5%)"+discount);
        System.out.println("Final bill:"+finalBill);





    }
}