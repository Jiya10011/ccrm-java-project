package edu.ccrm.domain;

import java.time.LocalDateTime;

public abstract class Person {

    private final long id;               // unique ID
    private Name fullName;               // immutable value object
    private String email;
    private boolean active = true;       // status: active/inactive
    private final LocalDateTime createdAt = LocalDateTime.now();

    protected Person(long id, Name fullName, String email) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive");
        this.id = id;
        this.fullName = fullName;
        this.email = email;
    }

    // Getters & Setters (Encapsulation)
    public long getId() { return id; }
    public Name getFullName() { return fullName; }
    public void setFullName(Name fullName) { this.fullName = fullName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    // Abstract method → must be implemented by subclasses
    public abstract String role();

    @Override
    public String toString() {
        return role() + "{" +
                "id=" + id +
                ", name=" + fullName +
                ", email=" + email +
                ", active=" + active +
                ", createdAt=" + createdAt +
                '}';
    }
}

