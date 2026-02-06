package com.mycompany.lab3.utils;

import java.time.LocalDate;
import java.util.List;

public class Validator {

    // Validate Developer ID format (DEV followed by 3 digits)
    public static boolean isValidDeveloperId(String devId) {
        if (devId == null || devId.length() != 6) {
            return false;
        }
        return devId.matches("DEV\\d{3}");
    }

    // Validate full name (must contain at least two words)
    public static boolean isValidFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            return false;
        }
        String[] words = fullName.trim().split("\\s+");
        return words.length >= 2;
    }

    // Validate programming languages list (cannot be empty)
    public static boolean isValidLanguageList(List<String> languages) {
        if (languages == null || languages.isEmpty()) {
            return false;
        }
        for (String lang : languages) {
            if (lang == null || lang.trim().isEmpty()) {
                return false;
            }
        }
        return true;
    }

    // Validate salary (must be positive integer, minimum 1000 USD)
    public static boolean isValidSalary(int salary) {
        return salary >= 1000;
    }

    // Validate project ID (cannot be empty)
    public static boolean isValidProjectId(String projectId) {
        return projectId != null && !projectId.trim().isEmpty();
    }

    // Validate project name (cannot be empty)
    public static boolean isValidProjectName(String projectName) {
        return projectName != null && !projectName.trim().isEmpty();
    }

    // Validate duration (must be positive integer, minimum 1 month)
    public static boolean isValidDuration(int duration) {
        return duration >= 1;
    }

    // Validate start date (cannot be in the past)
    public static boolean isValidStartDate(LocalDate startDate) {
        if (startDate == null) {
            return false;
        }
        return !startDate.isBefore(LocalDate.now());
    }

    // Validate that a string is a valid integer
    public static boolean isInteger(String str) {
        try {
            Integer.parseInt(str);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}
