package Utils;

public class Path {
    private final String lecturerPath = "database\\Lecturer.csv";
    private final String semesterPath = "database\\Semester.csv";
    private final String facultyPath = "database\\Faculty.csv";
    private final String lopHocPhanPath = "database\\lop_hoc_phan.csv";
    private final String lopSinhHoatPath = "database\\lop_sinh_hoat.csv";
    private final String subjectPath = "database\\Subject.csv";
    private final String studentPath = "database\\Student.csv";
    private final String accountPath = "database\\Account.csv";

    public String getLecturerPath() {
        return lecturerPath;
    }

    public String getSemesterPath() {
        return semesterPath;
    }

    public String getFacultyPath() {
        return facultyPath;
    }

    public String getLopHocPhanPath() {
        return lopHocPhanPath;
    }

    public String getLopSinhHoatPath() {
        return lopSinhHoatPath;
    }

    public String getSubjectPath() {
        return subjectPath;
    }

    public String getStudentPath() {
        return studentPath;
    }

    public String getAccountPath() {
        return accountPath;
    }
}
