package entity;

public class Manager extends User {

    private int expInYear;
    public Manager() {}

    public Manager(int expInYear) {
        this.expInYear = expInYear;
    }

    public Manager(int id, String username, String password, String email, int projectId, int expInYear) {
        super(id, username
                , password, email, projectId);
        this.expInYear = expInYear;
    }

    public int getExpInYear() {
        return expInYear;
    }

    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    @Override
    public String toString() {
        return "Manager{" +
                "id=" + getId() +
                ", fullName='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", projectId=" + getProjectId() +
                ", expInYear=" + expInYear +
                '}';
    }
}
