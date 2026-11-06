package Utils;

public class Header {
    private final String accountHeader = "user_name,password,salt,role,status,failed_login_attempts";
    private final String facultyHeader = "id,name";
    private final String lopSinhHoatHeader = "";
    private final String studentHeader = "";
    private final String teacherHeader = "";
    private final String registerCourseHeader = "";
    private final String lopHocPhanHeader = "";
    private final String semesterHeader = "";
    private final String subjectHeader = "";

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

    public String getTeacherHeader() {
        return teacherHeader;
    }

    public String getRegisterCourseHeader() {
        return registerCourseHeader;
    }

    public String getLopHocPhanHeader() {
        return lopHocPhanHeader;
    }

    public String getSemesterHeader() {
        return semesterHeader;
    }

    public String getSubjectHeader() {
        return subjectHeader;
    }
}
