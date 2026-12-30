package frontend;


import backend.controller.UserController;
import entity.Admin;
import utils.TableUtils;

import java.sql.SQLException;
import java.util.Scanner;

public class Program {

    private static final Scanner SCANNER = new Scanner(System.in);

    private static final UserController controller =
            new UserController();
    private static Admin loggedInAdmin;
    public static void main(String[] args) {
        while (true) {

            showMenu();

            int choice = inputInt("Choose: ");

            try {

                switch (choice) {

                    case 1:
                        getProjectUsers();
                        break;

                    case 2:
                        loginAdmin();
                        break;

                    case 3:
                        createEmployee();
                        break;

                    case 0:
                        System.out.println("Goodbye");
                        return;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (IllegalArgumentException e) {

                System.out.println("Validation error: "
                        + e.getMessage());

            } catch (SQLException e) {

                System.out.println("Database error: "
                        + e.getMessage());

            } catch (Exception e) {

                System.out.println("System error: "
                        + e.getMessage());
            }
        }
    }

    // Display menu
    private static void showMenu() {

        System.out.println("\n");
        System.out.println("======================================");
        System.out.println("       CANDIDATE MANAGEMENT");
        System.out.println("======================================");
        System.out.println("1. Get Employees and Managers By Project ID");
        System.out.println("2. Admin Login");
        System.out.println("3. Create Employee (admin only)");
        System.out.println("0. Exit");
        System.out.println("======================================");
    }


    private static void getProjectUsers() throws SQLException {
        int projectId = inputInt("Enter Project ID: ");
        TableUtils.printProjectUsers(controller.getProjectUsers(projectId));
    }

    private static void loginAdmin() throws SQLException {
        System.out.print("Enter Email: ");
        String email = SCANNER.nextLine().trim();
        System.out.print("Enter Password: ");
        String password = SCANNER.nextLine();
        loggedInAdmin = controller.loginAdmin(email, password);
        if (loggedInAdmin != null) {
            System.out.println("Admin login successful. Welcome, " + loggedInAdmin.getFullName() + ".");
        } else {
            System.out.println("Email or password is incorrect.");
        }
    }

    private static void createEmployee() throws SQLException {
        if (loggedInAdmin == null) {
            System.out.println("Please log in as admin first.");
            return;
        }
        String fullName = inputText("Full name: ");
        String email = inputText("Email: ");
        if (controller.createEmployee(fullName, email)) {
            System.out.println("Employee created. Default password: 123456");
        } else {
            System.out.println("Employee was not created.");
        }
    }

    private static String inputText(String message) {
        System.out.print(message);
        return SCANNER.nextLine().trim();
    }

    // Input integer
    private static int inputInt(String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(SCANNER.nextLine().trim());

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid integer!");
            }
        }
    }
}
