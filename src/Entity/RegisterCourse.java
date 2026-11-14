package Entity;

public class RegisterCourse {
    //ma_sv,ma_lhp,diem_chuyen_can,diem_giua_ky,diem_cuoi_ky
    private String StudentID;
    private String lopHocPhanID;
    private float diemChuyenCan;
    private float diemGiuaKy;
    private float diemCuoiKy;

    public RegisterCourse(String studentID, String lopHocPhanID, float diemChuyenCan, float diemGiuaKy, float diemCuoiKy) {
        StudentID = studentID;
        this.lopHocPhanID = lopHocPhanID;
        this.diemChuyenCan = diemChuyenCan;
        this.diemGiuaKy = diemGiuaKy;
        this.diemCuoiKy = diemCuoiKy;
    }

    public String getStudentID() {
        return StudentID;
    }

    public void setStudentID(String studentID) {
        StudentID = studentID;
    }

    public String getLopHocPhanID() {
        return lopHocPhanID;
    }

    public void setLopHocPhanID(String lopHocPhanID) {
        this.lopHocPhanID = lopHocPhanID;
    }

    public float getDiemChuyenCan() {
        return diemChuyenCan;
    }

    public void setDiemChuyenCan(float diemChuyenCan) {
        this.diemChuyenCan = diemChuyenCan;
    }

    public float getDiemGiuaKy() {
        return diemGiuaKy;
    }

    public void setDiemGiuaKy(float diemGiuaKy) {
        this.diemGiuaKy = diemGiuaKy;
    }

    public float getDiemCuoiKy() {
        return diemCuoiKy;
    }

    public void setDiemCuoiKy(float diemCuoiKy) {
        this.diemCuoiKy = diemCuoiKy;
    }
}
