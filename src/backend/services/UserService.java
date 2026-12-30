package backend.services;

import backend.repository.IUserRepository;
import backend.repository.UserRepository;
import entity.Employee;
import entity.Manager;
import entity.Admin;
import entity.User;
import utils.Validator;

import java.sql.SQLException;
import java.util.List;

public class UserService implements IUserService {
    private final IUserRepository userRepository;

    public UserService() {
        userRepository = new UserRepository();
    }

    @Override
    public List<User> getProjectUsers(int projectId) throws SQLException {
        if (projectId <= 0) {
            throw new IllegalArgumentException("Project ID must be greater than 0");
        }
        return userRepository.getProjectUsers(projectId);
    }

    @Override
    public Admin loginAdmin(String email, String password) throws SQLException {
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        if (!Validator.isValidPassword(password)) {
            throw new IllegalArgumentException("Password must contain 6 to 12 characters");
        }
        return userRepository.loginAdmin(email.trim(), password);
    }

    @Override
    public boolean createEmployee(String fullName, String email) throws SQLException {
        if (!Validator.isValidFullName(fullName)) {
            throw new IllegalArgumentException("Full name can contain letters and spaces only");
        }
        if (!Validator.isValidEmail(email)) {
            throw new IllegalArgumentException("Invalid email format");
        }
        return userRepository.createEmployee(fullName, email);
    }
}
