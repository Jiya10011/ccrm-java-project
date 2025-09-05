package edu.ccrm.domain;

public class Course {

    private final String code;       // e.g., CSE2006
    private String title;
    private int credits;             // typically 1–5
    private String department;
    private Semester semester;
    private Instructor instructor;   // may be null if unassigned

    // Private constructor (only Builder can call it)
    private Course(Builder builder) {
        this.code = builder.code;
        this.title = builder.title;
        this.credits = builder.credits;
        this.department = builder.department;
        this.semester = builder.semester;
        this.instructor = builder.instructor;
    }

    // --- Static nested Builder class ---
    public static class Builder {
        private final String code;
        private final String title;
        private int credits = 3; // default
        private String department = "GEN";
        private Semester semester = Semester.FALL;
        private Instructor instructor;

        public Builder(String code, String title) {
            this.code = code;
            this.title = title;
        }

        public Builder credits(int credits) {
            this.credits = credits;
            return this;
        }

        public Builder department(String department) {
            this.department = department;
            return this;
        }

        public Builder semester(Semester semester) {
            this.semester = semester;
            return this;
        }

        public Builder instructor(Instructor instructor) {
            this.instructor = instructor;
            return this;
        }

        public Course build() {
            return new Course(this);
        }
    }

    // --- Getters and setters ---
    public String getCode() { return code; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public Semester getSemester() { return semester; }
    public void setSemester(Semester semester) { this.semester = semester; }
    public Instructor getInstructor() { return instructor; }
    public void setInstructor(Instructor instructor) { this.instructor = instructor; }

    @Override
    public String toString() {
        return code + " - " + title + " (" + credits + " cr, " +
                department + ", " + semester +
                (instructor != null ? ", Instructor: " + instructor.getFullName() : "") +
                ")";
    }
}

