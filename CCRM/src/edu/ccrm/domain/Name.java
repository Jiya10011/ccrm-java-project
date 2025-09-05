package edu.ccrm.domain;

import java.util.Objects;

public final class Name {
    private final String first;
    private final String last;

    public Name(String first, String last) {
        this.first = Objects.requireNonNull(first, "First name cannot be null");
        this.last = Objects.requireNonNull(last, "Last name cannot be null");
    }

    public String getFirst() {
        return first;
    }

    public String getLast() {
        return last;
    }

    @Override
    public String toString() {
        return first + " " + last;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Name)) return false;
        Name name = (Name) o;
        return first.equals(name.first) && last.equals(name.last);
    }

    @Override
    public int hashCode() {
        return Objects.hash(first, last);
    }
}

