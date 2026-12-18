package service;

import entity.Student;
import exception.EntityNotFoundException;
import utility.IdGenerator;

import java.util.ArrayList;


public class StudentService {
    private ArrayList<Student> students = new ArrayList<>();

    public Student addStudent(String firstName, String lastName,
                              String email, String batch) {

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName, lastName, email, batch
        );

        students.add(student);
        return student;
    }

    public ArrayList<Student> listStudents() {
        return students;
    }

    public Student findStudentById(int id)
            throws EntityNotFoundException {

        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }

        throw new EntityNotFoundException(
                "Student not found with ID: " + id);
    }

    public void removeStudent(int id)
            throws EntityNotFoundException {

        Student student = findStudentById(id);
        student.setActive(false);
    }

    public void updateStudent(int id, String firstName,
                              String lastName, String email,
                              String batch)
            throws EntityNotFoundException {

        Student student = findStudentById(id);

        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);
    }

    public Student addStudent(String firstName,
                              String lastName, String batch) {

        Student student = new Student(
                IdGenerator.getNextStudentId(),
                firstName, lastName, batch
        );

        students.add(student);
        return student;
    }
}

