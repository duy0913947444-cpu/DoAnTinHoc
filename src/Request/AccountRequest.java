package Request;

import Enums.Role;
import Enums.Status;

public class AccountRequest {
    private String password;
    private Role role;
    private Status status;
    private Integer failedLoginAttempts;

    public AccountRequest() {
    }

    public AccountRequest(String password, Role role, Status status, Integer failedLoginAttempts) {
        this.password = password;
        this.role = role;
        this.status = status;
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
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
}
