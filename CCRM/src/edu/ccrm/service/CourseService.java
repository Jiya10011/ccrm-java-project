package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

/**
 * Interface for managing courses.
 */
public interface CourseService {
    Course add(Course course);
    Optional<Course> findByCode(String code);
    List<Course> list();
    void updateTitle(String code, String newTitle) throws NotFoundException;
    void deactivate(String code) throws NotFoundException;

    // Search using Streams
    Stream<Course> searchByDept(String dept);
    Stream<Course> searchByInstructor(String empId);
    Stream<Course> searchBySemester(Semester sem);
}
