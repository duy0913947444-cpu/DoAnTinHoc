package Service.Impl;

import DTO.SemesterDTO;
import Entity.Semester;
import Repository.ISemesterRepository;
import Request.SemesterRequest;
import Service.ISemsterService;
import Utils.Validate;

import java.time.LocalDate;
import java.util.ArrayList;

public class SemesterServiceImpl implements ISemsterService {
    private final ISemesterRepository semesterRepository;

    public SemesterServiceImpl(ISemesterRepository semesterRepository) {
        this.semesterRepository = semesterRepository;
    }

    @Override
    public ArrayList<SemesterDTO> findAll() {
        ArrayList<Semester> semesters = semesterRepository.findAll();
        ArrayList<SemesterDTO> results = new ArrayList<>();
        for (Semester semester: semesters){
            SemesterDTO semesterDTO = new SemesterDTO(semester.getName(), semester.getDateStart(),
                    semester.getDateFinish(), semester.getStatus());
            results.add(semesterDTO);
        }
        return results;
    }

    @Override
    public ArrayList<SemesterDTO> findByName(String subString) {

        if (Validate.isNullOrEmpty(subString)) return this.findAll();

        ArrayList<Semester> semesters = semesterRepository.findAll();
        ArrayList<SemesterDTO> results = new ArrayList<>();
        for (Semester semester: semesters){
            if (subString.equalsIgnoreCase(semester.getName())){
                SemesterDTO semesterDTO = new SemesterDTO(semester.getName(), semester.getDateStart(),
                        semester.getDateFinish(), semester.getStatus());
                results.add(semesterDTO);
            }
        }
        return results;
    }

    @Override
    public boolean createFaculty(ArrayList<SemesterRequest> semesterRequests) {

        if (semesterRequests.isEmpty()) return false;

        ArrayList<Semester> semesters = semesterRepository.findAll();
        int maxId = semesters.getLast().getId();

        ArrayList<Semester> results = new ArrayList<>();
        for (SemesterRequest semesterRequest: semesterRequests){
            Semester semester = new Semester(++maxId, semesterRequest.getName(), LocalDate.now(),
                    null, semesterRequest.getStatus());
            results.add(semester);
        }

        for (Semester semester: results){
            semesterRepository.save(semester);
        }
        return true;
    }

    @Override
    public boolean deleteFaculty(SemesterRequest semesterRequest) {
        if (!Validate.isNumberNuLL(semesterRequest.getId())){
            return semesterRepository.deleteById(semesterRequest.getId());
        }
        if (!Utils.Validate.isNullOrEmpty(semesterRequest.getName())){
            return semesterRepository.deleteByName(semesterRequest.getName());
        }
        return false;
    }
}
