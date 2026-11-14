package DTO;

public class RegisterCourseDTO {
    private String StudentName;
    private String lopHocPhanName;
    private float diemChuyenCan;
    private float diemGiuaKy;
    private float diemCuoiKy;

    public RegisterCourseDTO(String studentName, String lopHocPhanName, float diemChuyenCan, float diemGiuaKy, float diemCuoiKy) {
        StudentName = studentName;
        this.lopHocPhanName = lopHocPhanName;
        this.diemChuyenCan = diemChuyenCan;
        this.diemGiuaKy = diemGiuaKy;
        this.diemCuoiKy = diemCuoiKy;
    }

    public String getStudentName() {
        return StudentName;
    }

    public void setStudentName(String studentName) {
        StudentName = studentName;
    }

    public String getLopHocPhanName() {
        return lopHocPhanName;
    }

    public void setLopHocPhanName(String lopHocPhanName) {
        this.lopHocPhanName = lopHocPhanName;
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
