import java.util.*;

class Student {
    int rollNo;
    String name;
    int marks;

    Student(int rollNo, String name, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    public String toString() {
        return "Roll: " + rollNo + " | Name: " + name + " | Marks: " + marks;
    }
}

public class Main {
    static ArrayList<Student> studentList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n--- Student Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search by Roll No");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");
            
            int choice = sc.nextInt();

            if (choice == 1) addStudent();
            else if (choice == 2) viewStudents();
            else if (choice == 3) searchStudent();
            else if (choice == 4) {
                System.out.println("Exiting...");
                break;
            }
            else System.out.println("Invalid choice!");
        }
        sc.close();
    }

    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();
        studentList.add(new Student(roll, name, marks));
        System.out.println("Student Added Successfully!");
    }

    static void viewStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll No to Search: ");
        int roll = sc.nextInt();
        for (Student s : studentList) {
            if (s.rollNo == roll) {
                System.out.println("Found: " + s);
                return;
            }
        }
        System.out.println("Student not found.");
    }
}