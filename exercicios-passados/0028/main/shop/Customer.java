package shop;

import java.util.Objects;

// A registered customer. The email identifies the customer; the name can change.
public class Customer {

    private final String email;
    private String name;

    // Already correct.
    public Customer(String email, String name) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }
        this.email = email;
        this.name = name;
    }

    public String email() {
        return email;
    }

    public String name() {
        return name;
    }

    // Already correct.
    public void rename(String newName) {
        this.name = newName;
    }

    // Part A: this method has one bug.
    public boolean equals(Customer other) {
        return other != null && email.equalsIgnoreCase(other.email);
    }

    // Part B: this method has one bug.
    @Override
    public int hashCode() {
        return Objects.hash(email, name);
    }

    @Override
    public String toString() {
        return "Customer[" + email + "]";
    }
}
