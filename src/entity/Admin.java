package entity;

public class Admin extends User {
    public Admin() {
    }

    public Admin(int id, String fullName, String password, String email) {
        super(id, fullName, password, email, 0);
    }
}
