package Entity;

public class LopSinhHoat {
    private String id;
    private String name;
    private String facultyID;

    public LopSinhHoat(String id, String name, String facultyID) {
        this.id = id;
        this.name = name;
        this.facultyID = facultyID;
    }

    public LopSinhHoat() {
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

    public String getFacultyID() {
        return facultyID;
    }

    public void setFacultyID(String facultyID) {
        this.facultyID = facultyID;
    }
}
