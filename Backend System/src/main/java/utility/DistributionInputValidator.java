
/*
Author: CHEW RUI AN
*/
package utility;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class DistributionInputValidator {

    private static final SimpleDateFormat DATE_FORMAT = new SimpleDateFormat("yyyy-MM-dd");
    private static final int MAX_ID_LENGTH = 50;
    
    private DistributionInputValidator() {
        // Private constructor to prevent instantiation
    }

    /**
     * Validates that the input is a non-empty string.
     * 
     * @param input The input string to validate.
     * @return True if the input is non-empty, otherwise false.
     */
    public static boolean isNonEmptyString(String input) {
        return input != null && !input.trim().isEmpty();
    }

    /**
     * Validates that the input is a valid date in the format "yyyy-MM-dd".
     * 
     * @param dateStr The date string to validate.
     * @return True if the date is valid, otherwise false.
     */
    public static boolean isValidDate(String dateStr) {
        try {
            Date date = DATE_FORMAT.parse(dateStr);
            return DATE_FORMAT.format(date).equals(dateStr);
        } catch (ParseException e) {
            return false;
        }
    }

    /**
     * Validates that the input is a positive integer.
     * 
     * @param input The input string to validate.
     * @return True if the input is a positive integer, otherwise false.
     */
    public static boolean isPositiveInteger(String input) {
        try {
            int value = Integer.parseInt(input);
            return value > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates that the input is a valid ID (non-empty and within length limit).
     * 
     * @param id The ID string to validate.
     * @return True if the ID is valid, otherwise false.
     */
    public static boolean isValidId(String id) {
        return isNonEmptyString(id) && id.length() <= MAX_ID_LENGTH;
    }

    /**
     * Prompts the user for input and validates it.
     * 
     * @param prompt The prompt message to display.
     * @param validator The validation method to use.
     * @return The validated input.
     */
    public static String getValidatedInput(String prompt, InputValidatorFunction validator) {
        Scanner scanner = new Scanner(System.in);
        String input;
        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine();
            if (validator.validate(input)) {
                return input;
            } else {
                System.out.println("Invalid input. Please try again.");
            }
        }
    }

    @FunctionalInterface
    public interface InputValidatorFunction {
        boolean validate(String input);
    }
}
