
package utils;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

public class ScannerUtils {

    private static final Scanner sc = new Scanner(System.in);

    public static int inputInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số nguyên. Nhập lại:");
            }
        }
    }

    public static int inputIntPositive() {
        while (true) {
            int number = inputInt();

            if (number > 0) {
                return number;
            }

            System.err.println("Vui lòng nhập số nguyên không âm:");
        }
    }

    public static Float inputFloat() {
        while (true) {
            try {
                return Float.parseFloat(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số thực. Nhập lại:");
            }
        }
    }

    public static Double inputDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.err.println("Vui lòng nhập số thực. Nhập lại:");
            }
        }
    }

    public static String inputString() {
        while (true) {
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.err.println("Không được để trống. Nhập lại:");
        }
    }

    public static boolean inputYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = sc.nextLine().trim();
            if (value.equalsIgnoreCase("Y") || value.equalsIgnoreCase("YES")) return true;
            if (value.equalsIgnoreCase("N") || value.equalsIgnoreCase("NO") || value.isEmpty()) return false;
            System.err.println("Please enter Y or N.");
        }
    }

    public static LocalDate inputLocalDate() {
        System.out.println("Nhập theo định dạng yyyy-MM-dd:");

        while (true) {
            try {
                return LocalDate.parse(sc.nextLine().trim());
            } catch (DateTimeParseException e) {
                System.err.println("Ngày không hợp lệ. Nhập lại:");
            }
        }
    }
}
