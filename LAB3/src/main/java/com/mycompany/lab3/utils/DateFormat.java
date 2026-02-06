package com.mycompany.lab3.utils;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class DateFormat {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    // Parse date string to LocalDate
    public static LocalDate parseDate(String dateStr) throws DateTimeParseException {
        return LocalDate.parse(dateStr.trim(), FORMATTER);
    }

    // Format LocalDate to string
    public static String formatDate(LocalDate date) {
        return date.format(FORMATTER);
    }

    // Validate date string format
    public static boolean isValidDateFormat(String dateStr) {
        try {
            parseDate(dateStr);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }
}
