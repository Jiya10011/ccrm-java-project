package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Semester;

import java.util.*;
import java.util.stream.Stream;

/**
 * In-memory implementation of CourseService.
 * Stores courses in a HashMap by course code.
 */
public class InMemoryCourseService implements CourseService {

    private final Map<String, Course> byCode = new HashMap<>();

    @Override
    public Course add(Course course) {
        byCode.put(course.getCode(), course);
        return course;
    }

    @Override
    public Optional<Course> findByCode(String code) {
        return Optional.ofNullable(byCode.get(code));
    }

    @Override
    public List<Course> list() {
        return new ArrayList<>(byCode.values());
    }

    @Override
    public void updateTitle(String code, String newTitle) throws NotFoundException {
        Course c = byCode.get(code);
        if (c == null) {
            throw new NotFoundException("Course not found: " + code);
        }
        c.setTitle(newTitle);
    }

    @Override
    public void deactivate(String code) throws NotFoundException {
        Course c = byCode.get(code);
        if (c == null) {
            throw new NotFoundException("Course not found: " + code);
        }
        // we don't have an 'active' field in Course, so simulate by setting credits = 0
        c.setCredits(0);
    }

    @Override
    public Stream<Course> searchByDept(String dept) {
        return byCode.values().stream()
                .filter(c -> c.getDepartment().equalsIgnoreCase(dept));
    }

    @Override
    public Stream<Course> searchByInstructor(String empId) {
        return byCode.values().stream()
                .filter(c -> c.getInstructor() != null
                        && c.getInstructor().getEmployeeId().equalsIgnoreCase(empId));
    }

    @Override
    public Stream<Course> searchBySemester(Semester sem) {
        return byCode.values().stream()
                .filter(c -> c.getSemester() == sem);
    }
}
