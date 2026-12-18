package service;

import entity.Course;
import entity.Enrollment;
import entity.Student;
import exception.EntityNotFoundException;
import utility.IdGenerator;
import java.util.ArrayList;

public class EnrollmentService {

    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    private StudentService studentService;
    private CourseService courseService;

    public EnrollmentService(StudentService studentService,
                             CourseService courseService) {

        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException {

        Student student = studentService.findStudentById(studentId);
        Course course = courseService.findCourseById(courseId);

        if (!student.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot enroll an inactive student.");
        }

        if (!course.isActive()) {
            throw new IllegalArgumentException(
                    "Cannot enroll in an inactive course.");
        }

        Enrollment enrollment = new Enrollment(
                IdGenerator.getNextEnrollmentId(),
                studentId,
                courseId
        );

        enrollments.add(enrollment);

        return enrollment;
    }

    public ArrayList<Enrollment> getEnrollmentsByStudent(int studentId)
            throws EntityNotFoundException {

        studentService.findStudentById(studentId);

        ArrayList<Enrollment> result = new ArrayList<>();

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }

        return result;
    }

    public void updateEnrollmentStatus(int enrollmentId, String status)
            throws EntityNotFoundException {

        Enrollment enrollment = findEnrollmentById(enrollmentId);

        if (!status.equals("COMPLETED")
                && !status.equals("CANCELLED")
                && !status.equals("ACTIVE")) {

            throw new IllegalArgumentException(
                    "Invalid enrollment status.");
        }

        enrollment.setStatus(status);
    }

    public Enrollment findEnrollmentById(int id)
            throws EntityNotFoundException {

        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }

        throw new EntityNotFoundException(
                "Enrollment not found with ID: " + id);
    }

    public ArrayList<Enrollment> listEnrollments() {
        return enrollments;
    }
}
