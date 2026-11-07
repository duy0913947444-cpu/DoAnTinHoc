package Service.Impl;

import Entity.Faculty;
import Repository.IFacultyRepository;
import Service.IFacultyService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class FacultyServiceImpl implements IFacultyService {
    private final IFacultyRepository facultyRepository;

    public FacultyServiceImpl(IFacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Override
    public ArrayList<Faculty> findAll() {
        LinkedHashMap<String, Faculty> faculties = facultyRepository.findAll();
        ArrayList<Faculty> facultyArrayList = new ArrayList<>();

        for (Faculty faculty: faculties.values()){
            facultyArrayList.add(faculty);
        }
        return facultyArrayList;
    }

    @Override
    public ArrayList<Faculty> findByName(String subString) {

        LinkedHashMap<String, Faculty> faculties = facultyRepository.findAll();

        ArrayList<Faculty> facultyDTOS = new ArrayList<>();
        for (Faculty faculty: faculties.values()){
            if(faculty.getName().toLowerCase().contains(subString.toLowerCase())){
                facultyDTOS.add(faculty);
            }
        }
        return facultyDTOS;
    }

    @Override
    public Integer createFaculty(ArrayList<Faculty> facultyRequests) {
        LinkedHashMap<String, Faculty> facultiesFindAll = facultyRepository.findAll();
        Integer amountOfError = 0;
        ArrayList<Faculty> convertFaculties = new ArrayList<>();
        //Validate steps
        for (Faculty facultyRequest: facultyRequests){
            if(Validate.isNullOrEmpty(facultyRequest.getName()) || Validate.isNullOrEmpty(facultyRequest.getId())
                    || Validate.hasComma(facultyRequest.getName())){
                amountOfError++;
                continue;
            }
            if (facultiesFindAll.containsKey(facultyRequest.getId())){
                amountOfError++;
                continue;
            }
            //Du ca 2 attribute moi ghi vao
            convertFaculties.add(facultyRequest);
        }
        //save steps
        for (Faculty faculty: convertFaculties){
            facultyRepository.save(faculty);
        }
        return amountOfError;
    }
}
