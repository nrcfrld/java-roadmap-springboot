package main.java.com.hexchool.projectmanagement.services;

public abstract class BaseService {
    public void validateNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Number must be non-negative");
        }
    }

    public void validateString(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("String must not be null or empty");
        }
    }
}
