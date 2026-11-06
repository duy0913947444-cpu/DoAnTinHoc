package Request;

import Enums.SemesterStatus;

public class SemesterRequest {
    private Integer id;
    private String name;
    private SemesterStatus status;

    public SemesterRequest() {
    }

    public SemesterRequest(Integer id, String name, SemesterStatus status) {
        this.id = id;
        this.name = name;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SemesterStatus getStatus() {
        return status;
    }

    public void setStatus(SemesterStatus status) {
        this.status = status;
    }
}
