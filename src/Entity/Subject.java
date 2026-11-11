package Entity;

public class Subject {
    //ma_mon,ten_mon,so_tin_chi,ma_khoa,dung_chung
    private String id;
    private String name;
    private Integer soTinChi;
    private String facultyID;
    private Integer dungChung;

    public Subject(String id, String name, int soTinChi, String facultyID, int dungChung) {
        this.id = id;
        this.name = name;
        this.soTinChi = soTinChi;
        this.facultyID = facultyID;
        this.dungChung = dungChung;
    }

    public Subject() {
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

    public String getFacultyID() {
        return facultyID;
    }

    public void setFacultyID(String facultyID) {
        this.facultyID = facultyID;
    }

    public Integer getDungChung() {
        return dungChung;
    }

    public void setDungChung(int dungChung) {
        this.dungChung = dungChung;
    }
}
