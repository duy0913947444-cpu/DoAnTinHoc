package Entity;

import java.math.BigDecimal;

public class RegisterCourse {
    //ma_sv,ma_lhp,diem_chuyen_can,diem_giua_ky,diem_cuoi_ky
    private String studentID;
    private String lopHocPhanID;
    private BigDecimal diemChuyenCan;
    private BigDecimal diemGiuaKy;
    private BigDecimal diemCuoiKy;

    public RegisterCourse(String studentID, String lopHocPhanID, BigDecimal diemChuyenCan, BigDecimal diemGiuaKy, BigDecimal diemCuoiKy) {
        this.studentID = studentID;
        this.lopHocPhanID = lopHocPhanID;
        this.diemChuyenCan = diemChuyenCan;
        this.diemGiuaKy = diemGiuaKy;
        this.diemCuoiKy = diemCuoiKy;
    }

    //Khóa kép (ma_sv, ma_lhp) dùng làm key trong LinkedHashMap
    public String getKey() {
        return studentID + "_" + lopHocPhanID;
    }

    //Chưa có cột điểm nào được nhập
    public boolean hasNoScore() {
        return diemChuyenCan == null && diemGiuaKy == null && diemCuoiKy == null;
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
}
