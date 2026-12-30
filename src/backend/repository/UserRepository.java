package backend.repository;

import entity.Employee;
import entity.Manager;
import entity.Admin;
import entity.User;
import utils.DatabaseUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserRepository implements IUserRepository {
    @Override
    public List<User> getProjectUsers(int projectId) throws SQLException {
        List<User> users = new ArrayList<>();
        String sql = "SELECT id, full_name, email, password, exp_in_year, pro_skill, project_id, role "
                + "FROM Users WHERE project_id = ? AND role IN ('EMPLOYEE', 'MANAGER') ORDER BY role, id";
        try (Connection connection = DatabaseUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, projectId);
            try (ResultSet resultSet = statement.executeQuery()) {
                while (resultSet.next()) {
                    String role = resultSet.getString("role");
                    if ("MANAGER".equalsIgnoreCase(role)) {
                        users.add(new Manager(
                                resultSet.getInt("id"), resultSet.getString("full_name"),
                                resultSet.getString("password"), resultSet.getString("email"),
                                resultSet.getInt("project_id"), resultSet.getInt("exp_in_year")));
                    } else {
                        users.add(new Employee(
                                resultSet.getInt("id"), resultSet.getString("full_name"),
                                resultSet.getString("password"), resultSet.getString("email"),
                                resultSet.getInt("project_id"), resultSet.getString("pro_skill")));
                    }
                }
            }
        }
        return users;
    }

    @Override
    public Admin loginAdmin(String email, String password) throws SQLException {
        String sql = "SELECT id, full_name, email, password FROM Users "
                + "WHERE email = ? AND password = ? AND role = 'ADMIN'";
        try (Connection connection = DatabaseUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, email);
            statement.setString(2, password);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return new Admin(resultSet.getInt("id"), resultSet.getString("full_name"),
                            resultSet.getString("password"), resultSet.getString("email"));
                }
            }
        }
        return null;
    }

    @Override
    public boolean createEmployee(String fullName, String email) throws SQLException {
        String sql = "INSERT INTO Users (full_name, email, password, exp_in_year, pro_skill, project_id, role) "
                + "VALUES (?, ?, '123456', NULL, NULL, NULL, 'EMPLOYEE')";
        try (Connection connection = DatabaseUtils.getConnection();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, fullName.trim());
            statement.setString(2, email.trim());
            return statement.executeUpdate() == 1;
        }
    }
}
