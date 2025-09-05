package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;

import java.util.*;

/**
 * In-memory implementation of EnrollmentService.
 * Keeps track of student enrollments and marks.
 */
public class InMemoryEnrollmentService implements EnrollmentService {

    // Map of studentId -> List of Enrollments
    private final Map<Long, List<Enrollment>> byStudent = new HashMap<>();

    // Business rule: max credits allowed per student per semester
    private static final int MAX_CREDITS = 24;

    private final CourseService courseService;

    public InMemoryEnrollmentService(CourseService courseService) {
        this.courseService = courseService;
    }

    @Override
    public void enroll(long studentId, String courseCode)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException, NotFoundException {

        // 1. Check course exists
        var courseOpt = courseService.findByCode(courseCode);
        if (courseOpt.isEmpty()) {
            throw new NotFoundException("Course not found: " + courseCode);
        }

        // 2. Get student's enrollment list
        List<Enrollment> list = byStudent.computeIfAbsent(studentId, k -> new ArrayList<>());

        // 3. Check duplicate enrollment
        for (Enrollment e : list) {
            if (e.getCourseCode().equals(courseCode)) {
                throw new DuplicateEnrollmentException("Student " + studentId + " already enrolled in " + courseCode);
            }
        }

        // 4. Check credit limit
        int currentCredits = list.stream()
                .mapToInt(e -> courseService.findByCode(e.getCourseCode()).get().getCredits())
                .sum();
        int newCredits = currentCredits + courseOpt.get().getCredits();
        if (newCredits > MAX_CREDITS) {
            throw new MaxCreditLimitExceededException("Credit limit exceeded! (" + newCredits + " > " + MAX_CREDITS + ")");
        }

        // 5. Add enrollment
        list.add(new Enrollment(studentId, courseCode));
    }

    @Override
    public void unenroll(long studentId, String courseCode) throws NotFoundException {
        List<Enrollment> list = byStudent.get(studentId);
        if (list == null || list.isEmpty()) {
            throw new NotFoundException("No enrollments for student " + studentId);
        }
        boolean removed = list.removeIf(e -> e.getCourseCode().equals(courseCode));
        if (!removed) {
            throw new NotFoundException("Student " + studentId + " not enrolled in " + courseCode);
        }
    }

    @Override
    public void recordMarks(long studentId, String courseCode, double marks) throws NotFoundException {
        List<Enrollment> list = byStudent.get(studentId);
        if (list == null) {
            throw new NotFoundException("No enrollments for student " + studentId);
        }
        for (Enrollment e : list) {
            if (e.getCourseCode().equals(courseCode)) {
                e.recordMarks(marks);
                return;
            }
        }
        throw new NotFoundException("Student " + studentId + " not enrolled in " + courseCode);
    }

    @Override
    public List<Enrollment> listByStudent(long studentId) {
        return byStudent.getOrDefault(studentId, Collections.emptyList());
    }
}

