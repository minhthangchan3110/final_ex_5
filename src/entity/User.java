package entity;

public class User {
    private int id;
    private String fullName;
    private String password;
    private String email;
    private int projectId;

    public User() {
    }

    public User(int id,String fullName, String password, String email, int projectId) {
        this.id = id;
        this.fullName = fullName;
        this.password = password;
        this.email = email;
        this.projectId = projectId;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPassword() {
        return password;
    }

    public String getEmail() {
        return email;
    }

    public int getProjectId() {
        return projectId;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setProjectId(int projectId) {
        this.projectId = projectId;
    }

    @Override
    public String toString() {
        return "User{" +
                "fullName='" + fullName + '\'' +
                ", password='" + password + '\'' +
                ", email='" + email + '\'' +
                ", projectId=" + projectId +
                '}';
    }
}


