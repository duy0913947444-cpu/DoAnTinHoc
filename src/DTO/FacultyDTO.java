package DTO;

public class FacultyDTO {
    private String name;

    public FacultyDTO() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "FacultyDTO{" +
                "name='" + name + '\'' +
                '}';
    }
}
