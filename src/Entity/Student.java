package Entity;

import Enums.Gender;
import Enums.PersonStatus;

import java.time.LocalDate;

public class Student {
    private String id;
    private String fullName;
    private LocalDate DOB;
    private Gender gender;
    private String email;
    private String phoneNumber;
    private String lop_sinh_hoat_id;
    private PersonStatus personStatus;

    public Student() {
    }

    public Student(String id, String fullName, LocalDate DOB, Gender gender, String email, String phoneNumber, String lop_sinh_hoat_id, PersonStatus personStatus) {
        this.id = id;
        this.fullName = fullName;
        this.DOB = DOB;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.lop_sinh_hoat_id = lop_sinh_hoat_id;
        this.personStatus = personStatus;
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

    public String getLop_sinh_hoat_id() {
        return lop_sinh_hoat_id;
    }

    public void setLop_sinh_hoat_id(String lop_sinh_hoat_id) {
        this.lop_sinh_hoat_id = lop_sinh_hoat_id;
    }

    public PersonStatus getPersonStatus() {
        return personStatus;
    }

    public void setPersonStatus(PersonStatus personStatus) {
        this.personStatus = personStatus;
    }
}
