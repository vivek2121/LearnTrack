import entity.Course;
import entity.Enrollment;
import entity.Student;
import exception.EntityNotFoundException;
import service.CourseService;
import service.EnrollmentService;
import service.StudentService;

import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static StudentService studentService =
            new StudentService();
    private static CourseService courseService =
            new CourseService();
    private static EnrollmentService enrollmentService =
            new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {

        System.out.println("================================");
        System.out.println("       WELCOME TO LEARNTRACK");
        System.out.println("================================");

        boolean running = true;

        while (running) {

            displayMenu();

            try {
                int choice = readInt("Enter your choice: ");

                switch (choice) {

                    case 1:
                        addStudent();
                        break;

                    case 2:
                        viewStudents();
                        break;

                    case 3:
                        searchStudent();
                        break;

                    case 4:
                        updateStudent();
                        break;

                    case 5:
                        deactivateStudent();
                        break;

                    case 6:
                        addCourse();
                        break;

                    case 7:
                        viewCourses();
                        break;

                    case 8:
                        changeCourseStatus();
                        break;

                    case 9:
                        enrollStudent();
                        break;

                    case 10:
                        viewStudentEnrollments();
                        break;

                    case 11:
                        updateEnrollmentStatus();
                        break;

                    case 12:
                        viewAllEnrollments();
                        break;

                    case 0:
                        running = false;
                        System.out.println("Thank you for using LearnTrack!");
                        break;

                    default:
                        System.out.println("Invalid menu option. Try again.");
                }

            } catch (EntityNotFoundException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());

            } catch (Exception e) {

                System.out.println("Unexpected error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n========== MAIN MENU ==========");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student By ID");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");

        System.out.println("\n------ COURSE MANAGEMENT ------");
        System.out.println("6. Add Course");
        System.out.println("7. View All Courses");
        System.out.println("8. Activate / Deactivate Course");

        System.out.println("\n---- ENROLLMENT MANAGEMENT ----");
        System.out.println("9. Enroll Student");
        System.out.println("10. View Student Enrollments");
        System.out.println("11. Update Enrollment Status");
        System.out.println("12. View All Enrollments");

        System.out.println("\n0. Exit");
        System.out.println("================================");
    }

    private static int readInt(String message) {

        System.out.print(message);

        String input = scanner.nextLine().trim();

        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Please enter a valid number.");
        }
    }

    private static String readString(String message) {

        System.out.print(message);
        String value = scanner.nextLine().trim();

        if (value.isEmpty()) {
            throw new IllegalArgumentException(
                    "Input cannot be empty.");
        }

        return value;
    }

    // STUDENT MANAGEMENT

    private static void addStudent() {

        System.out.println("\n--- Add Student ---");

        String firstName = readString("First Name: ");
        String lastName = readString("Last Name: ");
        String email = readString("Email: ");
        String batch = readString("Batch: ");

        Student student = studentService.addStudent(
                firstName, lastName, email, batch);

        System.out.println("Student added successfully!");
        System.out.println(student);
    }

    private static void viewStudents() {

        System.out.println("\n--- Student List ---");

        ArrayList<Student> students =
                studentService.listStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent()
            throws EntityNotFoundException {

        int id = readInt("Enter Student ID: ");

        Student student = studentService.findStudentById(id);

        System.out.println("\nStudent Details:");
        System.out.println(student);
    }

    private static void updateStudent()
            throws EntityNotFoundException {

        int id = readInt("Enter Student ID: ");

        String firstName = readString("New First Name: ");
        String lastName = readString("New Last Name: ");
        String email = readString("New Email: ");
        String batch = readString("New Batch: ");

        studentService.updateStudent(
                id, firstName, lastName, email, batch);

        System.out.println("Student updated successfully!");
    }

    private static void deactivateStudent()
            throws EntityNotFoundException {

        int id = readInt("Enter Student ID: ");

        studentService.removeStudent(id);

        System.out.println("Student deactivated successfully!");
    }

    // COURSE MANAGEMENT

    private static void addCourse() {

        System.out.println("\n--- Add Course ---");

        String name = readString("Course Name: ");
        String description = readString("Description: ");
        int duration = readInt("Duration in weeks: ");

        if (duration <= 0) {
            throw new IllegalArgumentException(
                    "Duration must be greater than zero.");
        }

        Course course = courseService.addCourse(
                name, description, duration);

        System.out.println("Course added successfully!");
        System.out.println(course);
    }

    private static void viewCourses() {

        System.out.println("\n--- Course List ---");

        ArrayList<Course> courses =
                courseService.listCourses();

        if (courses.isEmpty()) {
            System.out.println("No courses found.");
            return;
        }

        for (Course course : courses) {
            System.out.println(course);
        }
    }

    private static void changeCourseStatus()
            throws EntityNotFoundException {

        int id = readInt("Enter Course ID: ");

        Course course = courseService.findCourseById(id);

        System.out.println("1. Activate Course");
        System.out.println("2. Deactivate Course");

        int choice = readInt("Enter choice: ");

        if (choice == 1) {

            courseService.activateCourse(id);
            System.out.println("Course activated successfully!");

        } else if (choice == 2) {

            courseService.deactivateCourse(id);
            System.out.println("Course deactivated successfully!");

        } else {

            System.out.println("Invalid choice.");
        }
    }

    // ENROLLMENT MANAGEMENT

    private static void enrollStudent()
            throws EntityNotFoundException {

        System.out.println("\n--- Enroll Student ---");

        int studentId = readInt("Enter Student ID: ");
        int courseId = readInt("Enter Course ID: ");

        Enrollment enrollment =
                enrollmentService.enrollStudent(
                        studentId, courseId);

        System.out.println("Enrollment successful!");
        System.out.println(enrollment);
    }

    private static void viewStudentEnrollments()
            throws EntityNotFoundException {

        int studentId = readInt("Enter Student ID: ");

        ArrayList<Enrollment> enrollments =
                enrollmentService.getEnrollmentsByStudent(studentId);

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found for this student.");
            return;
        }

        System.out.println("\n--- Student Enrollments ---");

        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }

    private static void updateEnrollmentStatus()
            throws EntityNotFoundException {

        int enrollmentId = readInt("Enter Enrollment ID: ");

        System.out.println("1. ACTIVE");
        System.out.println("2. COMPLETED");
        System.out.println("3. CANCELLED");

        int choice = readInt("Select status: ");

        String status;

        switch (choice) {

            case 1:
                status = "ACTIVE";
                break;

            case 2:
                status = "COMPLETED";
                break;

            case 3:
                status = "CANCELLED";
                break;

            default:
                throw new IllegalArgumentException(
                        "Invalid status selection.");
        }

        enrollmentService.updateEnrollmentStatus(
                enrollmentId, status);

        System.out.println("Enrollment status updated!");
    }

    private static void viewAllEnrollments() {

        System.out.println("\n--- All Enrollments ---");

        ArrayList<Enrollment> enrollments =
                enrollmentService.listEnrollments();

        if (enrollments.isEmpty()) {
            System.out.println("No enrollments found.");
            return;
        }

        for (Enrollment enrollment : enrollments) {
            System.out.println(enrollment);
        }
    }
}