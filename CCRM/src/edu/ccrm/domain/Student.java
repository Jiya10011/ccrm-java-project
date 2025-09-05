package edu.ccrm.domain;

import java.time.LocalDate;

/**
 * Student entity extends Person.
 * Adds regNo (registration number) and joinedOn (date of joining).
 */
public class Student extends Person {

    private final String regNo;           // unique registration number
    private LocalDate joinedOn = LocalDate.now();

    public Student(long id, String regNo, Name fullName, String email) {
        super(id, fullName, email);
        this.regNo = regNo;
    }

    public String getRegNo() { return regNo; }

    public LocalDate getJoinedOn() { return joinedOn; }
    public void setJoinedOn(LocalDate joinedOn) { this.joinedOn = joinedOn; }

    @Override
    public String role() {
        return "Student";
    }

    @Override
    public String toString() {
        return super.toString() +
                ", regNo='" + regNo + '\'' +
                ", joinedOn=" + joinedOn +
                '}';
    }
}
