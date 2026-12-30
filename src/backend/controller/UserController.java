package backend.controller;

import backend.services.IUserService;
import backend.services.UserService;
import entity.Employee;
import entity.Manager;
import entity.Admin;
import entity.User;

import java.sql.SQLException;
import java.util.List;

public class UserController {
    private final IUserService userService;

    public UserController() {
        userService = new UserService();
    }

    public List<User> getProjectUsers(int projectId) throws SQLException {
        return userService.getProjectUsers(projectId);
    }

    public Admin loginAdmin(String email, String password) throws SQLException {
        return userService.loginAdmin(email, password);
    }

    public boolean createEmployee(String fullName, String email) throws SQLException {
        return userService.createEmployee(fullName, email);
    }
}
