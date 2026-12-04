package Service.Impl;

import DTO.LopSinhHoatDTO;
import Entity.Faculty;
import Entity.LopSinhHoat;
import Repository.IFacultyRepository;
import Repository.ILopSinhHoatRepository;
import Repository.IStudentRepository;
import Service.ILopSinhHoatService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

public class LopSinhHoatServiceImpl implements ILopSinhHoatService {
    private final ILopSinhHoatRepository lopSinhHoatRepository;
    private final IFacultyRepository facultyRepository;
    private final IStudentRepository studentRepository;

    public LopSinhHoatServiceImpl(ILopSinhHoatRepository lopSinhHoatRepository, IFacultyRepository facultyRepository,
                                  IStudentRepository studentRepository) {
        this.lopSinhHoatRepository = lopSinhHoatRepository;
        this.facultyRepository = facultyRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID) {
        if (Validate.isNullOrEmpty(falcutyID) || Validate.hasComma(falcutyID)) return null;
        return lopSinhHoatRepository.findByFalcutyID(falcutyID);
    }

    @Override
    public ArrayList<LopSinhHoatDTO> findAll() {
        LinkedHashMap<String, LopSinhHoat> lopSinhHoats = lopSinhHoatRepository.findAll();
        ArrayList<LopSinhHoatDTO> result = new ArrayList<>();
        for (LopSinhHoat lopSinhHoat: lopSinhHoats.values()){
            LopSinhHoatDTO lopSinhHoatDTO = new LopSinhHoatDTO();
            lopSinhHoatDTO.setId(lopSinhHoat.getId());
            lopSinhHoatDTO.setName(lopSinhHoat.getName());
            Faculty faculty = facultyRepository.findByID(lopSinhHoat.getFacultyID());
            if (Objects.isNull(faculty)) continue;
            lopSinhHoatDTO.setFacultyName(faculty.getName());
            result.add(lopSinhHoatDTO);
        }
        return result;
    }

    @Override
    public boolean createLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO) {
        if (Objects.nonNull(lopSinhHoatRepository.findLopSinhHoatByID(lopSinhHoatDTO.getId())))
            return false;

        Faculty faculty = facultyRepository.findByName(lopSinhHoatDTO.getFacultyName());
        if (Objects.isNull(faculty)) return false;

        if (Validate.isNullOrEmpty(lopSinhHoatDTO.getName()) || Validate.hasComma(lopSinhHoatDTO.getName()))
            return false;
        //Lop sinh hoat is unique
        if (Objects.nonNull(lopSinhHoatRepository.findLopSinhHoatByName(lopSinhHoatDTO.getName())))
            return false;

        lopSinhHoatRepository.save(new LopSinhHoat(lopSinhHoatDTO.getId(), lopSinhHoatDTO.getName(),
                faculty.getId()));

        return true;
    }

    @Override
    public boolean updateLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO) {
        LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(lopSinhHoatDTO.getId());
        if (Objects.isNull(lopSinhHoat)) return false;
        Faculty faculty = facultyRepository.findByName(lopSinhHoatDTO.getFacultyName());
        if (Objects.isNull(faculty)) return false;

        if (Validate.isNullOrEmpty(lopSinhHoatDTO.getName()) || Validate.hasComma(lopSinhHoatDTO.getName()))
            return false;
        //Tên lớp sinh hoạt không trùng với lớp khác
        LopSinhHoat sameName = lopSinhHoatRepository.findLopSinhHoatByName(lopSinhHoatDTO.getName());
        if (Objects.nonNull(sameName) && !sameName.getId().equals(lopSinhHoat.getId())) return false;

        lopSinhHoat.setName(lopSinhHoatDTO.getName());
        lopSinhHoat.setFacultyID(faculty.getId());

        lopSinhHoatRepository.save(lopSinhHoat);
        return true;
    }

    @Override
    public int deleteLopSinhHoat(String lopSinhHoatID) {
        if (Objects.isNull(lopSinhHoatRepository.findLopSinhHoatByID(lopSinhHoatID))) return 1;
        if (!studentRepository.findByLopSinhHoatID(lopSinhHoatID).isEmpty()) return 2;

        if(lopSinhHoatRepository.deleteLopSinhHoat(lopSinhHoatID))
            return 3;
        return 4;
    }

    @Override
    public LopSinhHoatDTO findByLopSinhHoatID(String lopSinhHoatID) {
        LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(lopSinhHoatID);
        if (Objects.isNull(lopSinhHoat)) return null;

        Faculty faculty = facultyRepository.findByID(lopSinhHoat.getFacultyID());
        if (Objects.isNull(faculty)) return null;

        return new LopSinhHoatDTO(lopSinhHoat.getId(), lopSinhHoat.getName(),
                faculty.getName());
    }
}
