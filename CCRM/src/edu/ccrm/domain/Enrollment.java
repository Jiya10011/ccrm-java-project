package edu.ccrm.domain;

import java.time.LocalDateTime;

/**
 * Enrollment entity represents a student's enrollment in a course.
 * Stores marks and computed grade.
 */
public class Enrollment {

    private final long studentId;       // reference to Student.id
    private final String courseCode;    // reference to Course.code
    private final LocalDateTime enrolledOn = LocalDateTime.now();

    private Double marks;               // can be null if not graded
    private Grade grade;                // derived from marks

    public Enrollment(long studentId, String courseCode) {
        this.studentId = studentId;
        this.courseCode = courseCode;
    }

    // Getters
    public long getStudentId() { return studentId; }
    public String getCourseCode() { return courseCode; }
    public LocalDateTime getEnrolledOn() { return enrolledOn; }
    public Double getMarks() { return marks; }
    public Grade getGrade() { return grade; }

    // Record marks and compute grade
    public void recordMarks(double marks) {
        this.marks = marks;
        this.grade = Grade.fromMarks(marks);
    }

    @Override
    public String toString() {
        String gradeInfo = (grade == null) ? "(Not graded)" : grade + " (" + marks + ")";
        return "Enrollment{" +
                "studentId=" + studentId +
                ", courseCode='" + courseCode + '\'' +
                ", enrolledOn=" + enrolledOn +
                ", grade=" + gradeInfo +
                '}';
    }
}

