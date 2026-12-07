import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class Student {
    String id;
    String name;
    int marks;

    Student(String id, String name, int marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class StudentRecordManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        HashMap<String, Student> map = new HashMap<>();

        int choice;
        do {
            System.out.println("\n1. Add  2. Search  3. Update  4. Delete  5. Display  0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Student ID: "); String id = sc.nextLine();
                System.out.print("Name: "); String name = sc.nextLine();
                System.out.print("Marks: "); int marks = sc.nextInt(); sc.nextLine();
                Student s = new Student(id, name, marks);
                list.add(s);
                map.put(id, s);
                System.out.println("Student added.");
            } else if (choice == 2) {
                System.out.print("Student ID: "); String id = sc.nextLine();
                Student s = map.get(id);
                if (s == null) System.out.println("Student not found.");
                else s.display();
            } else if (choice == 3) {
                System.out.print("Student ID: "); String id = sc.nextLine();
                Student s = map.get(id);
                if (s == null) System.out.println("Student not found.");
                else {
                    System.out.print("New name: "); s.name = sc.nextLine();
                    System.out.print("New marks: "); s.marks = sc.nextInt(); sc.nextLine();
                    System.out.println("Student updated.");
                }
            } else if (choice == 4) {
                System.out.print("Student ID: "); String id = sc.nextLine();
                Student s = map.remove(id);
                if (s == null) System.out.println("Student not found.");
                else {
                    list.remove(s);
                    System.out.println("Student deleted.");
                }
            } else if (choice == 5) {
                if (list.isEmpty()) System.out.println("No student records.");
                for (Student s : list) s.display();
            } else if (choice != 0) {
                System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }
}
