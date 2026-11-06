package Entity;
import Enums.Role;
import Enums.Status;

public class Account {
    private String name;
    private String password;
    private String salt;
    private Role role;
    private Status status;
    private Integer failedLoginAttempts;

    public Account() {
        this.status = Status.HOAT_DONG;
        this.failedLoginAttempts = 0;
    }

    public Account(String name, String password, Role role, Status status) {
        this.name = name;
        this.password = password;
        this.role = role;
        this.status = status;
        this.failedLoginAttempts = 0;
    }

    public Account(String password, Role role, Status status, String salt, Integer failedLoginAttempts) {
        this.password = password;
        this.role = role;
        this.status = status;
        this.salt = salt;
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getSalt() {
        return salt;
    }

    public void setSalt(String salt) {
        this.salt = salt;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Integer getFailedLoginAttempts() {
        return failedLoginAttempts;
    }

    public void setFailedLoginAttempts(Integer failedLoginAttempts) {
        this.failedLoginAttempts = failedLoginAttempts;
    }

    @Override
    public String toString() {
        return "Account{" +
                "name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", salt='" + salt + '\'' +
                ", role=" + role +
                ", status=" + status +
                ", failedLoginAttempts=" + failedLoginAttempts +
                '}';
    }
}
