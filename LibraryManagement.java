import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private boolean issued;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
        this.issued = false;
    }

    void issueBook() {
        if (issued)
            System.out.println("Book is already issued.");
        else {
            issued = true;
            System.out.println("Book issued successfully.");
        }
    }

    void returnBook() {
        if (!issued)
            System.out.println("Book is not currently issued.");
        else {
            issued = false;
            System.out.println("Book returned successfully.");
        }
    }

    void display() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " + (issued ? "Issued" : "Available"));
    }
}

public class LibraryManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book title: ");
        String title = sc.nextLine();
        System.out.print("Enter author: ");
        String author = sc.nextLine();
        Book book = new Book(title, author);

        System.out.println("1. Issue Book");
        System.out.println("2. Return Book");
        System.out.println("3. Display Details");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) book.issueBook();
        else if (choice == 2) book.returnBook();
        else if (choice == 3) book.display();
        else System.out.println("Invalid choice.");

        if (choice == 1 || choice == 2) book.display();
        sc.close();
    }
}
