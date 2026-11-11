package DTO;

public class SubjectDTO {
    private String id;
    private String name;
    private Integer soTinChi;
    private String facultyName;
    private Integer dungChung;

    public SubjectDTO(String id, String name, int soTinChi, String facultyName, int dungChung) {
        this.id = id;
        this.name = name;
        this.soTinChi = soTinChi;
        this.facultyName = facultyName;
        this.dungChung = dungChung;
    }

    public SubjectDTO() {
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

    public Integer getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
    }

    public Integer getDungChung() {
        return dungChung;
    }

    public void setDungChung(int dungChung) {
        this.dungChung = dungChung;
    }
}
