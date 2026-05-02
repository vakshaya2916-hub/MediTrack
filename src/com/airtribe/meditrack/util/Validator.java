package com.airtribe.meditrack.util;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Validator {

    public static void validateName(String name) {
        if (name == null || name.isEmpty()) {
            throw new InvalidDataException("Invalid name");
        }
    }

    public static void validateAge(int age) {
        if (age < 23 || age > 80) {
            throw new InvalidDataException("Doctor age must be between 23 and 80");
        }
    }
}