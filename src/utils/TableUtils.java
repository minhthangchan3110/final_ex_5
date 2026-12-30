package utils;

import entity.Employee;
import entity.Manager;
import entity.User;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class TableUtils {

    private TableUtils() {
    }

    public static void printEmployees(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employees found!");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (Employee employee : employees) {
            rows.add(new String[]{
                    String.valueOf(employee.getId()),
                    employee.getFullName(),
                    employee.getEmail(),
                    String.valueOf(employee.getProjectId()),
                    employee.getProSkill()
            });
        }

        printTable(new String[]{"ID", "Full Name", "Email", "Project ID", "Skill"}, rows);
    }

    public static void printManagers(List<Manager> managers) {
        if (managers == null || managers.isEmpty()) {
            System.out.println("No managers found!");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (Manager manager : managers) {
            rows.add(new String[]{
                    String.valueOf(manager.getId()),
                    manager.getFullName(),
                    manager.getEmail(),
                    String.valueOf(manager.getProjectId()),
                    String.valueOf(manager.getExpInYear())
            });
        }

        printTable(new String[]{"ID", "Full Name", "Email", "Project ID", "Experience (years)"}, rows);
    }

    public static void printProjectUsers(List<User> users) {
        if (users == null || users.isEmpty()) {
            System.out.println("No employees or managers found for this project.");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (User user : users) {
            String role;
            String detail;
            if (user instanceof Manager) {
                role = "Manager";
                detail = ((Manager) user).getExpInYear() + " years experience";
            } else if (user instanceof Employee) {
                role = "Employee";
                detail = safe(((Employee) user).getProSkill());
            } else {
                continue;
            }
            rows.add(new String[]{role, String.valueOf(user.getId()), user.getFullName(),
                    user.getEmail(), String.valueOf(user.getProjectId()), detail});
        }

        printTable(new String[]{"Role", "ID", "Full Name", "Email", "Project ID", "Skill / Experience"}, rows);
    }

    private static void printTable(String[] headers, List<String[]> rows) {
        int[] widths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }
        for (String[] row : rows) {
            for (int i = 0; i < row.length; i++) {
                row[i] = safe(row[i]);
                widths[i] = Math.max(widths[i], row[i].length());
            }
        }

        printBorder(widths);
        printRow(headers, widths);
        printBorder(widths);
        for (String[] row : rows) {
            printRow(row, widths);
        }
        printBorder(widths);
    }

    private static void printRow(String[] cells, int[] widths) {
        System.out.print("|");
        for (int i = 0; i < cells.length; i++) {
            System.out.printf(" %-" + widths[i] + "s |", safe(cells[i]));
        }
        System.out.println();
    }

    private static void printBorder(int[] widths) {
        StringBuilder border = new StringBuilder("+");
        for (int width : widths) {
            char[] segment = new char[width + 2];
            Arrays.fill(segment, '-');
            border.append(segment).append('+');
        }
        System.out.println(border);
    }

    private static String safe(String value) {
        return value == null ? "" : value;
    }
}
