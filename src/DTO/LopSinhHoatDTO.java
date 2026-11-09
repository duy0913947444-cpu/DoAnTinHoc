package DTO;

public class LopSinhHoatDTO {
    private String id;
    private String name;
    private String facultyName;

    public LopSinhHoatDTO(String id, String name, String facultyName) {
        this.id = id;
        this.name = name;
        this.facultyName = facultyName;
    }

    public LopSinhHoatDTO() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }
}
