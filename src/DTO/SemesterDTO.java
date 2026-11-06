package DTO;

import Enums.SemesterStatus;

import java.time.LocalDate;
import java.util.Date;

public class SemesterDTO {
    private String name;
    private LocalDate dateStart;
    private LocalDate dateFinish;
    private SemesterStatus status;

    public SemesterDTO() {
    }

    public SemesterDTO(String name, LocalDate dateStart, LocalDate dateFinish, SemesterStatus status) {
        this.name = name;
        this.dateStart = dateStart;
        this.dateFinish = dateFinish;
        this.status = status;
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
