package Controller;

import Entity.Semester;
import Enums.Role;
import Service.ISemsterService;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class SemesterController {
    private final ISemsterService semsterService;


    public SemesterController(ISemsterService semsterService) {
        this.semsterService = semsterService;
    }
    public ArrayList<Semester> findAll(Role role){
        if (!Role.ADMIN.equals(role)) return null;
        return semsterService.findAll();
    }

    public ArrayList<Semester> findByName(String subString){
        return semsterService.findByName(subString);
    }

    public Semester findByID(String semesterID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return semsterService.findByID(semesterID);
    }

    public boolean updateSemester(Semester semester, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return semsterService.updateSemester(semester);
    }

    public boolean createSemester(Semester semester, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return semsterService.createSemester(semester);
    }

    public int changeStatus(String semesterID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return semsterService.changeStatus(semesterID);
    }

    public LinkedHashMap<String, Integer> findLopHocPhanMissingScore(String semesterID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return semsterService.findLopHocPhanMissingScore(semesterID);
    }
}
