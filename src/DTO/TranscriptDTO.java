package DTO;

import java.math.BigDecimal;
import java.util.List;

public class TranscriptDTO {
    private String studentID;
    private String studentName;
    private String semesterName;
    private List<RegisterCourseDTO> rows;
    private int tongTinChiDangKy;
    private BigDecimal gpaHocKy;
    private BigDecimal gpaTichLuy;
    private int tinChiTichLuy;

    public TranscriptDTO() {
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSemesterName() {
        return semesterName;
    }

    public void setSemesterName(String semesterName) {
        this.semesterName = semesterName;
    }

    public List<RegisterCourseDTO> getRows() {
        return rows;
    }

    public void setRows(List<RegisterCourseDTO> rows) {
        this.rows = rows;
    }

    public int getTongTinChiDangKy() {
        return tongTinChiDangKy;
    }

    public void setTongTinChiDangKy(int tongTinChiDangKy) {
        this.tongTinChiDangKy = tongTinChiDangKy;
    }

    public BigDecimal getGpaHocKy() {
        return gpaHocKy;
    }

    public void setGpaHocKy(BigDecimal gpaHocKy) {
        this.gpaHocKy = gpaHocKy;
    }

    public BigDecimal getGpaTichLuy() {
        return gpaTichLuy;
    }

    public void setGpaTichLuy(BigDecimal gpaTichLuy) {
        this.gpaTichLuy = gpaTichLuy;
    }

    public int getTinChiTichLuy() {
        return tinChiTichLuy;
    }

    public void setTinChiTichLuy(int tinChiTichLuy) {
        this.tinChiTichLuy = tinChiTichLuy;
    }
}
