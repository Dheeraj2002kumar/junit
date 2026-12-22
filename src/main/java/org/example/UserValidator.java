package org.example;

public class UserValidator {

    public void validateAge(int age) {
        if (age < 0 || age > 120) {
            throw new IllegalArgumentException("Age must be between 0 and 120");
        }
        if (age < 18) {
            throw new IllegalArgumentException("User must be at least 18 years old");
        }
    }

    public void validatePassword(String password) {
        if (password == null) {
            throw new NullPointerException("Password cannot be null");
        }
        if (password.length() < 8) {
            throw new IllegalArgumentException("Password must be at least 8 characters long");
        }
    }
}
