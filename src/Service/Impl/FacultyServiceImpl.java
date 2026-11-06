package Service.Impl;

import DTO.FacultyDTO;
import Entity.Faculty;
import Repository.IFacultyRepository;
import Request.FacultyRequest;
import Service.IFacultyService;
import Utils.Validate;

import java.util.ArrayList;

public class FacultyServiceImpl implements IFacultyService {
    private final IFacultyRepository facultyRepository;

    public FacultyServiceImpl(IFacultyRepository facultyRepository) {
        this.facultyRepository = facultyRepository;
    }

    @Override
    public ArrayList<FacultyDTO> findAll() {
        ArrayList<Faculty> faculties = facultyRepository.findAll();
        ArrayList<FacultyDTO> facultyDTOS = new ArrayList<>();
        for (Faculty faculty: faculties){
            FacultyDTO facultyDTO = new FacultyDTO();
            facultyDTO.setName(faculty.getName());
            facultyDTOS.add(facultyDTO);
        }
        return facultyDTOS;
    }

    @Override
    public ArrayList<FacultyDTO> findByName(String subString) {
        ArrayList<Faculty> faculties = facultyRepository.findAll();
        ArrayList<FacultyDTO> facultyDTOS = new ArrayList<>();
        for (Faculty faculty: faculties){
            if(faculty.getName().toLowerCase().contains(subString)){
                FacultyDTO facultyDTO = new FacultyDTO();
                facultyDTO.setName(faculty.getName());
                facultyDTOS.add(facultyDTO);
            }
        }
        return facultyDTOS;
    }

    @Override
    public void createFaculty(ArrayList<FacultyRequest> facultyRequests) {
        ArrayList<Faculty> facultiesFindAll = facultyRepository.findAll();
        int maxId = facultiesFindAll.getLast().getId();

        ArrayList<Faculty> convertFaculties = new ArrayList<>();
        //Convert steps
        for (FacultyRequest facultyRequest: facultyRequests){
            if(Validate.isNullOrEmpty(facultyRequest.getName())) continue;
            Faculty faculty = new Faculty(++maxId,facultyRequest.getName());
            convertFaculties.add(faculty);
        }
        //save steps
        for (Faculty faculty: convertFaculties){
            facultyRepository.save(faculty);
        }
    }

    @Override
    public boolean deleteFaculty(FacultyRequest facultyRequest) {
        if(Utils.Validate.isNullOrEmpty(facultyRequest.getName())) return false;
        //Convert
        Faculty faculty = new Faculty();
        faculty.setName(facultyRequest.getName());

        return facultyRepository.deleteFaculty(faculty);
    }
}
