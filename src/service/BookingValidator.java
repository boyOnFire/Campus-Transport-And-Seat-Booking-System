package service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 - Checks what the user typed before a booking is saved.
 */
public class BookingValidator {

    public void checkStudent(String studentId, String studentName) {
        // Two digits, a letter, a dash and four digits, e.g. 25P-1234
        if (!studentId.matches("\\d{2}[A-Z]-\\d{4}")) {
            throw new IllegalArgumentException("Student ID must look like 25P-1234.");
        }
        if (studentName.isEmpty()) {
            throw new IllegalArgumentException("Student name is required.");
        }
        if (!studentName.matches("[A-Za-z ]+")) {
            throw new IllegalArgumentException("Student name can only have letters and spaces.");
        }
    }

    // LocalDate.parse only accepts real dates, so 2027-02-45 or 2027-02-30 are rejected.
    public LocalDate checkDate(String dateText) {
        LocalDate date;
        try {
            date = LocalDate.parse(dateText);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Enter a real date as YYYY-MM-DD, for example 2026-12-15.");
        }
        if (date.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Travel date can't be in the past.");
        }
        return date;
    }
}
