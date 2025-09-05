package edu.ccrm.cli;

import edu.ccrm.domain.*;
import edu.ccrm.service.*;
import edu.ccrm.io.ImportExportService;
import edu.ccrm.util.RecursionUtil;

import java.util.List;
import java.util.Scanner;

/**
 * Main CLI application for Campus Course Registration Management (CCRM).
 */
public class CCRMApp {

    private final StudentService studentService = new InMemoryStudentService();
    private final CourseService courseService = new InMemoryCourseService();
    private final EnrollmentService enrollmentService = new InMemoryEnrollmentService(courseService);
    private final TranscriptService transcriptService = new InMemoryTranscriptService(enrollmentService, courseService);
    private final ImportExportService ioService = new ImportExportService();

    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new CCRMApp().run();
    }

    public void run() {
        while (true) {
            System.out.println("\n==== Campus Course Registration Management (CCRM) ====");
            System.out.println("1. Manage Students");
            System.out.println("2. Manage Courses");
            System.out.println("3. Manage Enrollments");
            System.out.println("4. Transcripts");
            System.out.println("5. Utilities (Recursion Demo)");
            System.out.println("6. Import/Export");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> manageStudents();
                case 2 -> manageCourses();
                case 3 -> manageEnrollments();
                case 4 -> manageTranscripts();
                case 5 -> utilitiesDemo();
                case 6 -> importExportDemo();
                case 0 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ---------------- STUDENT MENU ----------------
    private void manageStudents() {
        System.out.println("\n-- Manage Students --");
        System.out.println("1. Add Student");
        System.out.println("2. List Students");
        System.out.println("3. Update Email");
        System.out.println("4. Deactivate Student");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        try {
            switch (choice) {
                case 1 -> {
                    System.out.print("RegNo: ");
                    String regNo = scanner.nextLine();
                    System.out.print("First Name: ");
                    String fn = scanner.nextLine();
                    System.out.print("Last Name: ");
                    String ln = scanner.nextLine();
                    System.out.print("Email: ");
                    String email = scanner.nextLine();
                    Student s = studentService.add(regNo, new Name(fn, ln), email);
                    System.out.println("Added: " + s);
                }
                case 2 -> studentService.list().forEach(System.out::println);
                case 3 -> {
                    System.out.print("Student ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("New Email: ");
                    String email = scanner.nextLine();
                    studentService.updateEmail(id, email);
                    System.out.println("Updated.");
                }
                case 4 -> {
                    System.out.print("Student ID: ");
                    long id = scanner.nextLong();
                    scanner.nextLine();
                    studentService.deactivate(id);
                    System.out.println("Deactivated.");
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- COURSE MENU ----------------
    private void manageCourses() {
        System.out.println("\n-- Manage Courses --");
        System.out.println("1. Add Course");
        System.out.println("2. List Courses");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        try {
            switch (choice) {
                case 1 -> {
                    System.out.print("Course Code: ");
                    String code = scanner.nextLine();
                    System.out.print("Title: ");
                    String title = scanner.nextLine();
                    System.out.print("Credits: ");
                    int credits = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Department: ");
                    String dept = scanner.nextLine();
                    Course c = new Course.Builder(code, title)
                            .credits(credits).department(dept).build();
                    courseService.add(c);
                    System.out.println("Added: " + c);
                }
                case 2 -> courseService.list().forEach(System.out::println);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- ENROLLMENT MENU ----------------
    private void manageEnrollments() {
        System.out.println("\n-- Manage Enrollments --");
        System.out.println("1. Enroll Student");
        System.out.println("2. Record Marks");
        System.out.println("3. List Enrollments by Student");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        try {
            switch (choice) {
                case 1 -> {
                    System.out.print("Student ID: ");
                    long sid = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Course Code: ");
                    String code = scanner.nextLine();
                    enrollmentService.enroll(sid, code);
                    System.out.println("Enrolled.");
                }
                case 2 -> {
                    System.out.print("Student ID: ");
                    long sid = scanner.nextLong();
                    scanner.nextLine();
                    System.out.print("Course Code: ");
                    String code = scanner.nextLine();
                    System.out.print("Marks: ");
                    double marks = scanner.nextDouble();
                    scanner.nextLine();
                    enrollmentService.recordMarks(sid, code, marks);
                    System.out.println("Recorded.");
                }
                case 3 -> {
                    System.out.print("Student ID: ");
                    long sid = scanner.nextLong();
                    scanner.nextLine();
                    enrollmentService.listByStudent(sid).forEach(System.out::println);
                }
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ---------------- TRANSCRIPT MENU ----------------
    private void manageTranscripts() {
        System.out.print("Enter Student ID: ");
        long sid = scanner.nextLong();
        scanner.nextLine();
        System.out.println(transcriptService.printTranscript(sid));
    }

    // ---------------- UTILITIES MENU ----------------
    private void utilitiesDemo() {
        System.out.println("\n-- Utilities (Recursion) --");
        System.out.println("Factorial(5) = " + RecursionUtil.factorial(5));
        System.out.println("Fibonacci(7) = " + RecursionUtil.fibonacci(7));
        System.out.println("GCD(48,18) = " + RecursionUtil.gcd(48, 18));
    }

    // ---------------- IMPORT/EXPORT MENU ----------------
    private void importExportDemo() {
        try {
            List<Student> students = studentService.list();
            ioService.exportToCsv(students, "students.csv");
            ioService.exportToJson(students, "students.json");
            System.out.println("Exported student data to CSV and JSON.");
            System.out.println("Backup folder: " + ioService.createBackup());
        } catch (Exception e) {
            System.out.println("Error during import/export: " + e.getMessage());
        }
    }
}

