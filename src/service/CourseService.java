package service;

import entity.Course;
import exception.EntityNotFoundException;
import utility.IdGenerator;

import java.util.ArrayList;

public class CourseService {

    private ArrayList<Course> courses = new ArrayList<>();

    public Course addCourse(String name, String description,
                            int duration) {

        Course course = new Course(
                IdGenerator.getNextCourseId(),
                name, description, duration
        );

        courses.add(course);
        return course;
    }

    public ArrayList<Course> listCourses() {
        return courses;
    }

    public Course findCourseById(int id)
            throws EntityNotFoundException {

        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }

        throw new EntityNotFoundException(
                "Course not found with ID: " + id);
    }

    public void deactivateCourse(int id)
            throws EntityNotFoundException {

        Course course = findCourseById(id);
        course.setActive(false);
    }

    public void activateCourse(int id)
            throws EntityNotFoundException {

        Course course = findCourseById(id);
        course.setActive(true);
    }
}

