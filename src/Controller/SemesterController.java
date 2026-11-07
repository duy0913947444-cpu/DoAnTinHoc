package Controller;

import Entity.Semester;
import Service.ISemsterService;

import java.util.ArrayList;

public class SemesterController {
    private final ISemsterService semsterService;


    public SemesterController(ISemsterService semsterService) {
        this.semsterService = semsterService;
    }
    public ArrayList<Semester> findAll(){
        return semsterService.findAll();
    }

    public ArrayList<Semester> findByName(String subString){
        return semsterService.findByName(subString);
    }
}
