package entity;

public class Employee extends User {
    private String proSkill;

    public Employee() {}

    public Employee(String proSkill) {
        this.proSkill = proSkill;
    }

    public Employee(int id, String fullName, String password, String email, int projectId, String proSkill) {
        super(id, fullName, password, email, projectId);
        this.proSkill = proSkill;
    }

    public String getProSkill() {
        return proSkill;
    }

    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + getId() +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", projectId=" + getProjectId() +
                ", proSkill='" + proSkill + '\'' +
                '}';
    }
}
