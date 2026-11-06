package Controller;

import DTO.FacultyDTO;
import Request.FacultyRequest;
import Service.IFacultyService;

import java.util.ArrayList;

public class FacultyController {
    private final IFacultyService facultyService;

    public FacultyController(IFacultyService facultyService) {
        this.facultyService = facultyService;
    }

    public ArrayList<FacultyDTO> findAll(){
        return facultyService.findAll();
    }

    public ArrayList<FacultyDTO> findByName(String subString){
        return facultyService.findByName(subString);
    }

    public void createFaculty(ArrayList<FacultyRequest> facultyRequests){
        facultyService.createFaculty(facultyRequests);
    }

    public boolean deleteFaculty(FacultyRequest facultyRequest){
        return facultyService.deleteFaculty(facultyRequest);
    }
}
