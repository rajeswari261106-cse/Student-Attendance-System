import java.util.ArrayList;
import java.util.Scanner;

// Student class
class Student {
    int rollNo;
    String name;
    int totalClasses;
    int presentCount;

    Student(int r, String n) {
        rollNo = r;
        name = n;
        totalClasses = 0;
        presentCount = 0;
    }

    void markPresent() {
        presentCount++;
        totalClasses++;
    }

    void markAbsent() {
        totalClasses++;
    }

    void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name   : " + name);
        System.out.println("Present: " + presentCount);
        System.out.println("Total  : " + totalClasses);
        System.out.println("-----------------------");
    }
}

// Main class
public class AttendanceSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Attendance Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Mark Attendance");
            System.out.println("3. View Attendance");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                addStudent();
            } 
            else if (choice == 2) {
                markAttendance();
            } 
            else if (choice == 3) {
                viewAttendance();
            } 
            else if (choice == 4) {
                System.out.println("Thank you!");
                break;
            } 
            else {
                System.out.println("Invalid choice");
            }
        }
    }

    // Add student
    static void addStudent() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();
        sc.nextLine(); // clear buffer

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        students.add(new Student(roll, name));
        System.out.println("Student Added Successfully!");
    }

    // Mark attendance
    static void markAttendance() {
        System.out.print("Enter Roll No: ");
        int roll = sc.nextInt();

        for (Student s : students) {
            if (s.rollNo == roll) {
                System.out.print("Enter P for Present / A for Absent: ");
                char ch = sc.next().charAt(0);

                if (ch == 'P' || ch == 'p') {
                    s.markPresent();
                } else {
                    s.markAbsent();
                }

                System.out.println("Attendance Marked!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // View attendance
    static void viewAttendance() {
        if (students.size() == 0) {
            System.out.println("No students added yet!");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }
}
