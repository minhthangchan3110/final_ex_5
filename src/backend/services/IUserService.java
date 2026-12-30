package backend.services;

import entity.Employee;
import entity.Manager;
import entity.Admin;
import entity.User;

import java.sql.SQLException;
import java.util.List;

public interface IUserService {

    List<User> getProjectUsers(int projectId) throws SQLException;
    Admin loginAdmin(String email, String password) throws SQLException;
    boolean createEmployee(String fullName, String email) throws SQLException;

}
