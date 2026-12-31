import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return id + " | " + name + " | " + marks;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(101, "Shubham Kumar Rai", 92));
        students.add(new Student(102, "Amit Kumar", 85));

        while (true) {
            System.out.println("\n1. Add Student  2. View Students  3. Search by ID  4. Exit");
            System.out.print("Choice: ");
            if (!sc.hasNext()) break;
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Marks: ");
                double marks = sc.nextDouble();
                students.add(new Student(id, name, marks));
                System.out.println("Student added successfully!");
            } else if (choice == 2) {
                System.out.println("ID | Name | Marks");
                students.forEach(System.out::println);
            } else if (choice == 3) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                students.stream()
                        .filter(s -> s.id == id)
                        .findFirst()
                        .ifPresentOrElse(
                                s -> System.out.println("Found: " + s),
                                () -> System.out.println("Student not found"));
            } else {
                break;
            }
        }
        System.out.println("Thank you!");
        sc.close();
    }
}
