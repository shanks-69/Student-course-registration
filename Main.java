import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // --- PRE-CREATED COURSES ---
        Course c1 = new Course(101, "Java Programming", 40);
        Course c2 = new Course(102, "Data Structures", 30);
        Course c3 = new Course(103, "Operating Systems", 50);

        // Show course options
        System.out.println("Available Courses:");
        System.out.println("1. " + c1.getCourseName());
        System.out.println("2. " + c2.getCourseName());
        System.out.println("3. " + c3.getCourseName());

        // --- GET STUDENT DETAILS ---
        System.out.println("Enter Student ID:");
        int studentId = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Student Name:");
        String studentName = sc.nextLine();

        Student student = new Student(studentId, studentName);

        // --- LET USER CHOOSE A COURSE ---
        System.out.println("Choose a course (1-3):");
        int choice = sc.nextInt();

        Course selectedCourse;

        if (choice == 1) {
            selectedCourse = c1;
        } else if (choice == 2) {
            selectedCourse = c2;
        } else if (choice == 3) {
            selectedCourse = c3;
        } else {
            System.out.println("Invalid choice!");
            return;
        }

        // Create registration system
        Registration reg = new Registration();

        // Register student into selected course
        reg.registerStudent(student, selectedCourse);

        // Output
        System.out.println("\n--- STUDENT REGISTERED SUCCESSFULLY ---");
        System.out.println(student);
        System.out.println(selectedCourse);

        sc.close();
    }
}
