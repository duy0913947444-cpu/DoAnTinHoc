package Controller;

import DTO.FacultyDTO;
import DTO.SemesterDTO;
import Request.SemesterRequest;
import Service.ISemsterService;

import java.util.ArrayList;

public class SemesterController {
    private final ISemsterService semsterService;


    public SemesterController(ISemsterService semsterService) {
        this.semsterService = semsterService;
    }
    public ArrayList<SemesterDTO> findAll(){
        return semsterService.findAll();
    }

    public ArrayList<SemesterDTO> findByName(String subString){
        return semsterService.findByName(subString);
    }

    public boolean createFaculty(ArrayList<SemesterRequest> semesterRequests){
        return semsterService.createFaculty(semesterRequests);
    }

    public boolean deleteFaculty(SemesterRequest semesterRequest){
        return semsterService.deleteFaculty(semesterRequest);
    }
}
