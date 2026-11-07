package Utils;

public class Path {
    private final String accountPath = "database\\tai_khoan.csv";
    private final String facultyPath = "database\\khoa.csv";
    private final String lopSinhHoatPath = "database\\lop_sinh_hoat.csv";
    private final String studentPath = "database\\sinh_vien.csv";
    private final String lecturerPath = "database\\giang_vien.csv";
    private final String subjectPath = "database\\mon_hoc.csv";
    private final String semesterPath = "database\\hoc_ky.csv";
    private final String lopHocPhanPath = "database\\lop_hoc_phan.csv";
    private final String registerCoursePath = "database\\dang_ky.csv";

    public String getAccountPath() {
        return accountPath;
    }

    public String getFacultyPath() {
        return facultyPath;
    }

    public String getLopSinhHoatPath() {
        return lopSinhHoatPath;
    }

    public String getStudentPath() {
        return studentPath;
    }

    public String getLecturerPath() {
        return lecturerPath;
    }

    public String getSubjectPath() {
        return subjectPath;
    }

    public String getSemesterPath() {
        return semesterPath;
    }

    public String getLopHocPhanPath() {
        return lopHocPhanPath;
    }

    public String getRegisterCoursePath() {
        return registerCoursePath;
    }
}