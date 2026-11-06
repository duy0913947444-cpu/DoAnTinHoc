package DTO;

import Enums.Role;
import Enums.Status;

public class AccountDTO {
    private String name;
    private Role role;
    private Status status;
    private Integer failedLoginAttempts;

    public AccountDTO() {
    }

    public AccountDTO(String name, Role role, Status status, Integer failedLoginAttempts) {
        this.name = name;
        this.role = role;
        this.status = status;
        this.failedLoginAttempts = failedLoginAttempts;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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
        return "AccountDTO{" +
                "name='" + name + '\'' +
                ", role=" + role +
                ", status=" + status +
                ", failedLoginAttempts=" + failedLoginAttempts +
                '}';
    }
}
