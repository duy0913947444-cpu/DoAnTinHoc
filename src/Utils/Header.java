package Utils;

public class Header {
    private final String accountHeader = "ten_dang_nhap,mat_khau_bam,salt,vai_tro,trang_thai,so_lan_sai";
    private final String facultyHeader = "ma_khoa,ten_khoa";
    private final String lopSinhHoatHeader = "ma_lop,ten_lop,ma_khoa";
    private final String studentHeader = "ma_sv,ho_ten,ngay_sinh,gioi_tinh,email,so_dien_thoai,ma_lop,trang_thai";
    private final String lecturerHeader = "ma_gv,ho_ten,ngay_sinh,gioi_tinh,email,so_dien_thoai,ma_khoa,trang_thai";
    private final String subjectHeader = "ma_mon,ten_mon,so_tin_chi,ma_khoa,dung_chung";
    private final String semesterHeader = "ma_hoc_ky,ten_hoc_ky,ngay_bat_dau,ngay_ket_thuc,trang_thai";
    private final String lopHocPhanHeader = "ma_lhp,ma_mon,ma_hoc_ky,ma_gv,si_so_toi_da";
    private final String registerCourseHeader = "ma_sv,ma_lhp,diem_chuyen_can,diem_giua_ky,diem_cuoi_ky";

    public String getAccountHeader() {
        return accountHeader;
    }

    public String getFacultyHeader() {
        return facultyHeader;
    }

    public String getLopSinhHoatHeader() {
        return lopSinhHoatHeader;
    }

    public String getStudentHeader() {
        return studentHeader;
    }

    public String getLecturerHeader() {
        return lecturerHeader;
    }

    public String getSubjectHeader() {
        return subjectHeader;
    }

    public String getSemesterHeader() {
        return semesterHeader;
    }

    public String getLopHocPhanHeader() {
        return lopHocPhanHeader;
    }

    public String getRegisterCourseHeader() {
        return registerCourseHeader;
    }
}