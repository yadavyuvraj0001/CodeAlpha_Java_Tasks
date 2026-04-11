import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== STUDENT GRADE TRACKER =====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Show Summary Report");
            System.out.println("4. Search Student by Name");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    showSummaryReport();
                    break;
                case 4:
                    searchStudentByName();
                    break;
                case 5:
                    System.out.println("Exiting program... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Please enter a valid option.");
            }
        } while (choice != 5);

        sc.close();
    }

    public static void addStudent() {
        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter student marks: ");
        double marks = sc.nextDouble();
        sc.nextLine();

        if (marks < 0 || marks > 100) {
            System.out.println("Invalid marks! Please enter marks between 0 and 100.");
            return;
        }

        Student student = new Student(name, marks);
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public static void viewAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.println("\n--- Student Records ---");
        for (Student student : students) {
            student.displayStudent();
        }
    }

    public static void showSummaryReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        double total = 0;
        double highest = students.get(0).getMarks();
        double lowest = students.get(0).getMarks();
        String highestStudent = students.get(0).getName();
        String lowestStudent = students.get(0).getName();

        for (Student student : students) {
            double marks = student.getMarks();
            total += marks;

            if (marks > highest) {
                highest = marks;
                highestStudent = student.getName();
            }

            if (marks < lowest) {
                lowest = marks;
                lowestStudent = student.getName();
            }
        }

        double average = total / students.size();

        System.out.println("\n===== SUMMARY REPORT =====");
        System.out.println("Total Students : " + students.size());
        System.out.println("Average Marks  : " + average);
        System.out.println("Highest Marks  : " + highest + " by " + highestStudent);
        System.out.println("Lowest Marks   : " + lowest + " by " + lowestStudent);
    }

    public static void searchStudentByName() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        System.out.print("Enter student name to search: ");
        String searchName = sc.nextLine();

        boolean found = false;

        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(searchName)) {
                System.out.println("Student found:");
                student.displayStudent();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found.");
        }
    }
}