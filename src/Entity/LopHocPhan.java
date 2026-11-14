package Entity;

public class LopHocPhan {
    //ma_lhp,ma_mon,ma_hoc_ky,ma_gv,si_so_toi_da
    private String id;
    private String subjectID;
    private String semesterID;
    private String lecturerID;
    private int soSiToiDa;

    public LopHocPhan(String id, String subjectID, String semesterID, String lecturerID, int soSiToiDa) {
        this.id = id;
        this.subjectID = subjectID;
        this.semesterID = semesterID;
        this.lecturerID = lecturerID;
        this.soSiToiDa = soSiToiDa;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSubjectID() {
        return subjectID;
    }

    public void setSubjectID(String subjectID) {
        this.subjectID = subjectID;
    }

    public String getSemesterID() {
        return semesterID;
    }

    public void setSemesterID(String semesterID) {
        this.semesterID = semesterID;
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
}
