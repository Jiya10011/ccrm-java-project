package edu.ccrm.service;

import edu.ccrm.domain.Enrollment;

import java.util.List;

/**
 * Interface for managing student enrollments in courses.
 */
public interface EnrollmentService {
    void enroll(long studentId, String courseCode)
            throws DuplicateEnrollmentException, MaxCreditLimitExceededException, NotFoundException;

    void unenroll(long studentId, String courseCode) throws NotFoundException;

    void recordMarks(long studentId, String courseCode, double marks) throws NotFoundException;

    List<Enrollment> listByStudent(long studentId);
}
