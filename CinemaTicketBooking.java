import java.util.Scanner;

public class CinemaTicketBooking {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
        System.out.print("Enter movie type (Action/Comedy/Drama): ");
        String movie = sc.nextLine().toLowerCase();
        System.out.print("Enter seat category (Regular/Premium/Recliner): ");
        String seat = sc.nextLine().toLowerCase();
        System.out.print("Enter number of tickets: ");
        int tickets = sc.nextInt();

        int price;
        switch (seat) {
            case "regular": price = 150; break;
            case "premium": price = 250; break;
            case "recliner": price = 400; break;
            default:
                System.out.println("Invalid seat category.");
                sc.close();
                return;
        }

        if (!movie.equals("action") && !movie.equals("comedy") && !movie.equals("drama")) {
            System.out.println("Invalid movie type.");
            sc.close();
            return;
        }

        int total = price * tickets;
        if (tickets >= 5) total -= total * 10 / 100;
        System.out.println("Total ticket cost: Rs." + total);
        sc.close();
    }
}
