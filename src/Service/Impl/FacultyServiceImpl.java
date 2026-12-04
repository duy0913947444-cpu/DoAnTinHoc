package Service.Impl;

import Controller.LopSinhHoatController;
import Entity.Faculty;
import Enums.Role;
import Repository.IFacultyRepository;
import Repository.ILecturerRepository;
import Repository.ILopSinhHoatRepository;
import Repository.ISubjectRepository;
import Service.IFacultyService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class FacultyServiceImpl implements IFacultyService {
    private final IFacultyRepository facultyRepository;
    private final ILopSinhHoatRepository lopSinhHoatRepository;
    private final ILecturerRepository lecturerRepository;
    private final ISubjectRepository subjectRepository;

    public FacultyServiceImpl(IFacultyRepository facultyRepository, ILopSinhHoatRepository lopSinhHoatRepository,
                              ILecturerRepository lecturerRepository, ISubjectRepository subjectRepository) {
        this.facultyRepository = facultyRepository;
        this.lopSinhHoatRepository = lopSinhHoatRepository;
        this.lecturerRepository = lecturerRepository;
        this.subjectRepository = subjectRepository;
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
        if (Validate.isNullOrEmpty(subString)) return new ArrayList<>();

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
    public boolean createFaculty(Faculty facultyRequest) {
        Faculty faculty = facultyRepository.findByID(facultyRequest.getId());
        if (Objects.nonNull(faculty)) return false;

        if (Validate.isNullOrEmpty(facultyRequest.getName()) || Validate.hasComma(facultyRequest.getName()))
            return false;
        //faculty name is unique
        if (Objects.nonNull(facultyRepository.findByName(facultyRequest.getName()))) return false;
        facultyRepository.save(facultyRequest);
        return true;
    }

    @Override
    public boolean updateFaculty(Faculty faculty) {
        Faculty facultyDB = facultyRepository.findByID(faculty.getId());
        if (Objects.isNull(facultyDB)) return false;
        if (Validate.isNullOrEmpty(faculty.getName()) || Validate.hasComma(faculty.getName()))
            return false;
        //Tên khoa không trùng với khoa khác
        Faculty sameName = facultyRepository.findByName(faculty.getName());
        if (Objects.nonNull(sameName) && !sameName.getId().equals(faculty.getId())) return false;

        facultyDB.setName(faculty.getName());
        facultyRepository.save(facultyDB);
        return true;
    }

    @Override
    public int deleteFalcuty(String falcutyID) {
        Faculty facultyDB = facultyRepository.findByID(falcutyID);
        if (Objects.isNull(facultyDB)) return 1;
        if(!lopSinhHoatRepository.findByFalcutyID(falcutyID).isEmpty() || !lecturerRepository.findByFacultyID(falcutyID).isEmpty()
            || !subjectRepository.findByFaculty(falcutyID).isEmpty())
            return 2;
        if(facultyRepository.deleteFaculty(falcutyID))
            return 3;
        return 4;
    }

    @Override
    public Faculty findByID(String facultyID) {
        return facultyRepository.findByID(facultyID);
    }
}
