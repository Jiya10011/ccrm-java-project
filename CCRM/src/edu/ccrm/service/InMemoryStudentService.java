package edu.ccrm.service;

import edu.ccrm.domain.Name;
import edu.ccrm.domain.Student;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * In-memory implementation of StudentService.
 * Stores students in HashMaps.
 */
public class InMemoryStudentService implements StudentService {

    private final Map<Long, Student> byId = new HashMap<>();
    private final Map<String, Student> byRegNo = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1000); // auto-increment IDs

    @Override
    public Student add(String regNo, Name name, String email) {
        long id = idGenerator.incrementAndGet();
        Student student = new Student(id, regNo, name, email);
        byId.put(id, student);
        byRegNo.put(regNo, student);
        return student;
    }

    @Override
    public Optional<Student> findById(long id) {
        return Optional.ofNullable(byId.get(id));
    }

    @Override
    public Optional<Student> findByRegNo(String regNo) {
        return Optional.ofNullable(byRegNo.get(regNo));
    }

    @Override
    public List<Student> list() {
        return new ArrayList<>(byId.values());
    }

    @Override
    public void updateEmail(long id, String email) throws NotFoundException {
        Student s = byId.get(id);
        if (s == null) {
            throw new NotFoundException("Student not found with id=" + id);
        }
        s.setEmail(email);
    }

    @Override
    public void deactivate(long id) throws NotFoundException {
        Student s = byId.get(id);
        if (s == null) {
            throw new NotFoundException("Student not found with id=" + id);
        }
        s.deactivate();
    }
}
