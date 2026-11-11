package DTO;

import Enums.Gender;
import Enums.PersonStatus;

import java.time.LocalDate;

public class StudentDTO {
    private String id;
    private String fullName;
    private LocalDate DOB;
    private Gender gender;
    private String email;
    private String phoneNumber;
    private String lopSinhHoatName;
    private String facultyName;
    private PersonStatus personStatus;

    public StudentDTO() {
    }

    public StudentDTO(String id, String fullName, LocalDate DOB, Gender gender, String email, String phoneNumber, String lopSinhHoatName, String facultyName, PersonStatus personStatus) {
        this.id = id;
        this.fullName = fullName;
        this.DOB = DOB;
        this.gender = gender;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.lopSinhHoatName = lopSinhHoatName;
        this.facultyName = facultyName;
        this.personStatus = personStatus;
    }

    public String getFacultyName() {
        return facultyName;
    }

    public void setFacultyName(String facultyName) {
        this.facultyName = facultyName;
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

    public String getLopSinhHoatName() {
        return lopSinhHoatName;
    }

    public void setLopSinhHoatName(String lopSinhHoatName) {
        this.lopSinhHoatName = lopSinhHoatName;
    }

    public PersonStatus getPersonStatus() {
        return personStatus;
    }

    public void setPersonStatus(PersonStatus personStatus) {
        this.personStatus = personStatus;
    }
}
