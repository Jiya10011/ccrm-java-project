package edu.ccrm.service;

import edu.ccrm.domain.Name;
import edu.ccrm.domain.Student;

import java.util.List;
import java.util.Optional;

/**
 * Interface for managing students.
 */
public interface StudentService {
    Student add(String regNo, Name name, String email);
    Optional<Student> findById(long id);
    Optional<Student> findByRegNo(String regNo);
    List<Student> list();
    void updateEmail(long id, String email) throws NotFoundException;
    void deactivate(long id) throws NotFoundException;
}

