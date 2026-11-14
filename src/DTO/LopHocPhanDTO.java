package DTO;

public class LopHocPhanDTO {
    private String id;
    private String subjectName;
    private String semesterName;
    private String lecturerID;
    private String lecturerName;
    private int soSiToiDa;
    private int soTinChi;
    private int siSoHienTai;



    public String getLecturerName() {
        return lecturerName;
    }

    public void setLecturerName(String lecturerName) {
        this.lecturerName = lecturerName;
    }

    public LopHocPhanDTO(String id, String subjectName, String semesterName, String lecturerID, int soSiToiDa) {
        this.id = id;
        this.subjectName = subjectName;
        this.semesterName = semesterName;
        this.lecturerID = lecturerID;
        this.soSiToiDa = soSiToiDa;
    }

    public LopHocPhanDTO(String id, String subjectName, String semesterName, String lecturerID, String lecturerName, int soSiToiDa) {
        this.id = id;
        this.subjectName = subjectName;
        this.semesterName = semesterName;
        this.lecturerID = lecturerID;
        this.lecturerName = lecturerName;
        this.soSiToiDa = soSiToiDa;
    }

    public LopHocPhanDTO() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public String getSemesterName() {
        return semesterName;
    }

    public void setSemesterName(String semesterName) {
        this.semesterName = semesterName;
    }

    public String getLecturerID() {
        return lecturerID;
    }

    public void setLecturerID(String lecturerID) {
        this.lecturerID = lecturerID;
    }

    public int getSoSiToiDa() {
        return soSiToiDa;
    }

    public void setSoSiToiDa(int soSiToiDa) {
        this.soSiToiDa = soSiToiDa;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public int getSiSoHienTai() {
        return siSoHienTai;
    }

    public void setSiSoHienTai(int siSoHienTai) {
        this.siSoHienTai = siSoHienTai;
    }
}
