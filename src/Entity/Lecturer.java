package Entity;

import Enums.Gender;
import Enums.PersonStatus;

import java.time.LocalDate;

public class Lecturer {
    //ma_gv,ho_ten,ngay_sinh,gioi_tinh,email,so_dien_thoai,ma_khoa,trang_thai
    private String id;
    private String fullName;
    private LocalDate DOB;
    private Gender gender;
    private String email;
    private String phoneNumber;
    private String FacultyID;
    private PersonStatus status;

    public Lecturer(String id, String fullName, LocalDate DOB, Gender gender, String email, String phoneNumber, String facultyID, PersonStatus status) {
        this.id = id;
        this.fullName = fullName;
        this.DOB = DOB;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        FacultyID = facultyID;
        this.status = status;
    }

    public Lecturer() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public LocalDate getDOB() {
        return DOB;
    }

    public void setDOB(LocalDate DOB) {
        this.DOB = DOB;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getFacultyID() {
        return FacultyID;
    }

    public void setFacultyID(String facultyID) {
        FacultyID = facultyID;
    }

    public PersonStatus getStatus() {
        return status;
    }

    public void setStatus(PersonStatus status) {
        this.status = status;
    }
}
