package Controller;

import Entity.Faculty;
import Enums.Role;
import Service.IFacultyService;

import java.util.ArrayList;

public class FacultyController {
    private final IFacultyService facultyService;

    public FacultyController(IFacultyService facultyService) {
        this.facultyService = facultyService;
    }

    public ArrayList<Faculty> findAll(Role role){
        if (!Role.ADMIN.equals(role)) return null;
        return facultyService.findAll();
    }

    public ArrayList<Faculty> findByName(String subString){
        return facultyService.findByName(subString);
    }

    public boolean createFaculty(Faculty facultyRequest, Role role){
        if (!Role.ADMIN.equals(role)) return false;
        return facultyService.createFaculty(facultyRequest);
    }

    public boolean updateFalcuty(Faculty faculty, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return facultyService.updateFaculty(faculty);
    }

    public int deleteFalcuty(String falcutyID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return facultyService.deleteFalcuty(falcutyID);
    }

    public Faculty findByID(Role role, String facultyID) {
        if (!Role.ADMIN.equals(role)) return null;
        return facultyService.findByID(facultyID);
    }
}
