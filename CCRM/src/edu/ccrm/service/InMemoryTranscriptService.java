package edu.ccrm.service;

import edu.ccrm.domain.Course;
import edu.ccrm.domain.Enrollment;
import edu.ccrm.domain.Grade;

import java.util.List;

/**
 * In-memory implementation of TranscriptService.
 * Uses EnrollmentService and CourseService to compute GPA & transcripts.
 */
public class InMemoryTranscriptService implements TranscriptService {

    private final EnrollmentService enrollmentService;
    private final CourseService courseService;

    public InMemoryTranscriptService(EnrollmentService enrollmentService, CourseService courseService) {
        this.enrollmentService = enrollmentService;
        this.courseService = courseService;
    }

    @Override
    public double computeGPA(long studentId) {
        List<Enrollment> enrollments = enrollmentService.listByStudent(studentId);

        int totalCredits = 0;
        int weightedPoints = 0;

        for (Enrollment e : enrollments) {
            if (e.getGrade() != null) {
                Course c = courseService.findByCode(e.getCourseCode()).orElse(null);
                if (c != null) {
                    int credits = c.getCredits();
                    totalCredits += credits;
                    weightedPoints += credits * e.getGrade().getPoints();
                }
            }
        }

        return (totalCredits == 0) ? 0.0 : (double) weightedPoints / totalCredits;
    }

    @Override
    public String printTranscript(long studentId) {
        List<Enrollment> enrollments = enrollmentService.listByStudent(studentId);
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for Student ").append(studentId).append("\n");
        sb.append("-------------------------------------------------\n");

        for (Enrollment e : enrollments) {
            Course c = courseService.findByCode(e.getCourseCode()).orElse(null);
            if (c != null) {
                sb.append(c.getCode()).append(" - ").append(c.getTitle())
                        .append(" [").append(c.getCredits()).append(" cr] : ");
                if (e.getGrade() == null) {
                    sb.append("Not graded\n");
                } else {
                    sb.append(e.getGrade()).append(" (").append(e.getMarks()).append(")\n");
                }
            }
        }

        double gpa = computeGPA(studentId);
        sb.append("-------------------------------------------------\n");
        sb.append("GPA: ").append(String.format("%.2f", gpa)).append("\n");

        return sb.toString();
    }
}
