package Controller;

import Entity.Faculty;
import Service.IFacultyService;

import java.util.ArrayList;

public class FacultyController {
    private final IFacultyService facultyService;

    public FacultyController(IFacultyService facultyService) {
        this.facultyService = facultyService;
    }

    public ArrayList<Faculty> findAll(){
        return facultyService.findAll();
    }

    public ArrayList<Faculty> findByName(String subString){
        return facultyService.findByName(subString);
    }

    public void createFaculty(ArrayList<Faculty> facultyRequests){
        facultyService.createFaculty(facultyRequests);
    }

}
