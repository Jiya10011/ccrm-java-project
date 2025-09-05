package edu.ccrm.domain;

/**
 * Instructor entity extends Person.
 * Adds an employeeId field (unique identifier for instructors).
 */
public class Instructor extends Person {

    private final String employeeId;   // unique ID for instructor

    public Instructor(long id, String employeeId, Name fullName, String email) {
        super(id, fullName, email);
        this.employeeId = employeeId;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    @Override
    public String role() {
        return "Instructor";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", employeeId='" + employeeId + '\'' +
                '}';
    }
}
