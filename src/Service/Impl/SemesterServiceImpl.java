package Service.Impl;

import Entity.Semester;
import Enums.SemesterStatus;
import Repository.ISemesterRepository;
import Service.ISemsterService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

public class SemesterServiceImpl implements ISemsterService {
    private final ISemesterRepository semesterRepository;

    public SemesterServiceImpl(ISemesterRepository semesterRepository) {
        this.semesterRepository = semesterRepository;
    }

    @Override
    public ArrayList<Semester> findAll() {
        LinkedHashMap<String, Semester> semesters = semesterRepository.findAll();

        return new ArrayList<>(semesters.values());
    }

    @Override
    public ArrayList<Semester> findByName(String subString) {

        if (Validate.isNullOrEmpty(subString)) return this.findAll();

        LinkedHashMap<String, Semester> semesters = semesterRepository.findAll();
        ArrayList<Semester> results = new ArrayList<>();

        for (Semester semester: semesters.values()){
            if (subString.equalsIgnoreCase(semester.getName())){
                results.add(semester);
            }
        }

        return results;
    }

    @Override
    public int createSemester(ArrayList<Semester> semesterRequests) {
        int amountOfError = 0;

        LinkedHashMap<String, Semester> semesters = semesterRepository.findAll();

        ArrayList<Semester> results = new ArrayList<>();
        for (Semester semesterRequest: semesterRequests){
            if (semesters.containsKey(semesterRequest.getId())) {
                ++amountOfError;
                continue;
            }
            if(Validate.isNullOrEmpty(semesterRequest.getId()) || Validate.isNullOrEmpty(semesterRequest.getName())
                    || Objects.isNull(semesterRequest.getDateStart()) || Objects.isNull(semesterRequest.getDateFinish())){
                ++amountOfError;
                continue;
            }
            Semester semester = new Semester(semesterRequest.getId(), semesterRequest.getName(), semesterRequest.getDateStart(),
                    semesterRequest.getDateFinish(), SemesterStatus.CHUA_MO);
            results.add(semester);
        }

        for (Semester semester: results){
            semesterRepository.save(semester);
        }
        return amountOfError;
    }

}
