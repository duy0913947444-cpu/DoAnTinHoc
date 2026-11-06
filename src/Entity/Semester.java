package Entity;

import Enums.SemesterStatus;

import java.time.LocalDate;

public class Semester {
    //ma_hoc_ky,ten_hoc_ky,ngay_bat_dau,ngay_ket_thuc,trang_thai
    private Integer id;
    private String name;
    private LocalDate dateStart;
    private LocalDate dateFinish;
    private SemesterStatus status;

    public Semester() {
    }

    public Semester(Integer id, String name, LocalDate dateStart, LocalDate dateFinish, SemesterStatus status) {
        this.id = id;
        this.name = name;
        this.dateStart = dateStart;
        this.dateFinish = dateFinish;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDate getDateStart() {
        return dateStart;
    }

    public void setDateStart(LocalDate dateStart) {
        this.dateStart = dateStart;
    }

    public LocalDate getDateFinish() {
        return dateFinish;
    }

    public void setDateFinish(LocalDate dateFinish) {
        this.dateFinish = dateFinish;
    }

    public SemesterStatus getStatus() {
        return status;
    }

    public void setStatus(SemesterStatus status) {
        this.status = status;
    }
}
