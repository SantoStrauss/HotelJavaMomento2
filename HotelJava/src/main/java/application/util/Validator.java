package application.util;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

/**
 * Utility class for input validation
 */
public class Validator {
    
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    /**
     * Validates if a string is not null or empty
     */
    public static boolean isValidString(String input) {
        return input != null && !input.trim().isEmpty();
    }
    
    /**
     * Validates email format
     */
    public static boolean isValidEmail(String email) {
        if (!isValidString(email)) {
            return false;
        }
        return email.contains("@") && email.contains(".");
    }
    
    /**
     * Validates if a number is positive
     */
    public static boolean isPositiveNumber(Double number) {
        return number != null && number > 0;
    }
    
    /**
     * Validates if a number is non-negative
     */
    public static boolean isNonNegativeNumber(Integer number) {
        return number != null && number >= 0;
    }
    
    /**
     * Parses a date string in format yyyy-MM-dd
     */
    public static LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, DATE_FORMATTER);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Invalid date format. Use yyyy-MM-dd");
        }
    }
    
    /**
     * Validates if a date is not in the future
     */
    public static boolean isNotFutureDate(LocalDate date) {
        return date != null && !date.isAfter(LocalDate.now());
    }
    
    /**
     * Validates if a person is at least 18 years old
     */
    public static boolean isAdult(LocalDate birthDate) {
        return birthDate != null && birthDate.isBefore(LocalDate.now().minusYears(18));
    }
    
    /**
     * Validates phone number (basic validation)
     */
    public static boolean isValidPhoneNumber(String phone) {
        if (!isValidString(phone)) {
            return false;
        }
        // Remove common separators
        String cleanPhone = phone.replaceAll("[\\s()-]", "");
        // Check if it contains only digits and plus sign
        return cleanPhone.matches("[+]?[0-9]{7,15}");
    }
    
    /**
     * Validates Long ID
     */
    public static boolean isValidId(Long id) {
        return id != null && id > 0;
    }
}
