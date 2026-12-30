
package utils;

import java.util.regex.Pattern;

public class Validator {

    private static final String EMAIL_REGEX =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

    public static boolean isValidEmail(String email) {

        return email != null
                && Pattern.matches(EMAIL_REGEX, email);
    }

    public static boolean isValidPassword(String password) {
        return password != null && password.length() >= 6 && password.length() <= 12;
    }

    public static boolean isValidFullName(String fullName) {
        return fullName != null
                && fullName.trim().matches("[\\p{L}]+(?:\\s+[\\p{L}]+)*");
    }
}
