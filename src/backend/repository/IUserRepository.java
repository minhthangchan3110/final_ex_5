package backend.repository;

import entity.Employee;
import entity.Manager;
import entity.User;
import entity.Admin;

import java.sql.SQLException;
import java.util.List;

public interface IUserRepository {
    List<User> getProjectUsers(int projectId) throws SQLException;
    Admin loginAdmin(String email, String password) throws SQLException;
    boolean createEmployee(String fullName, String email) throws SQLException;
}
