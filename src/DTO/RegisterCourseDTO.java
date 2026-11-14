package DTO;

import java.math.BigDecimal;

public class RegisterCourseDTO {
    private String studentID;
    private String lopHocPhanID;
    private String subjectName;
    private int soTinChi;
    private String semesterName;
    private BigDecimal diemChuyenCan;
    private BigDecimal diemGiuaKy;
    private BigDecimal diemCuoiKy;
    private String studentName;
    private String subjectID;
    private BigDecimal tongKet;
    private BigDecimal thang4;
    private String ketQua;

    public RegisterCourseDTO(String studentID, String lopHocPhanID, String subjectName, int soTinChi, String semesterName,
                             BigDecimal diemChuyenCan, BigDecimal diemGiuaKy, BigDecimal diemCuoiKy) {
        this.studentID = studentID;
        this.lopHocPhanID = lopHocPhanID;
        this.subjectName = subjectName;
        this.soTinChi = soTinChi;
        this.semesterName = semesterName;
        this.diemChuyenCan = diemChuyenCan;
        this.diemGiuaKy = diemGiuaKy;
        this.diemCuoiKy = diemCuoiKy;
    }

    public RegisterCourseDTO() {
    }

    public String getStudentID() {
        return studentID;
    }

    public void setStudentID(String studentID) {
        this.studentID = studentID;
    }

    public String getLopHocPhanID() {
        return lopHocPhanID;
    }

    public void setLopHocPhanID(String lopHocPhanID) {
        this.lopHocPhanID = lopHocPhanID;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public String getSemesterName() {
        return semesterName;
    }

    public void setSemesterName(String semesterName) {
        this.semesterName = semesterName;
    }

    public BigDecimal getDiemChuyenCan() {
        return diemChuyenCan;
    }

    public void setDiemChuyenCan(BigDecimal diemChuyenCan) {
        this.diemChuyenCan = diemChuyenCan;
    }

    public BigDecimal getDiemGiuaKy() {
        return diemGiuaKy;
    }

    public void setDiemGiuaKy(BigDecimal diemGiuaKy) {
        this.diemGiuaKy = diemGiuaKy;
    }

    public BigDecimal getDiemCuoiKy() {
        return diemCuoiKy;
    }

    public void setDiemCuoiKy(BigDecimal diemCuoiKy) {
        this.diemCuoiKy = diemCuoiKy;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getSubjectID() {
        return subjectID;
    }

    public void setSubjectID(String subjectID) {
        this.subjectID = subjectID;
    }

    public BigDecimal getTongKet() {
        return tongKet;
    }

    public void setTongKet(BigDecimal tongKet) {
        this.tongKet = tongKet;
    }

    public BigDecimal getThang4() {
        return thang4;
    }

    public void setThang4(BigDecimal thang4) {
        this.thang4 = thang4;
    }

    public String getKetQua() {
        return ketQua;
    }

    public void setKetQua(String ketQua) {
        this.ketQua = ketQua;
    }
}
