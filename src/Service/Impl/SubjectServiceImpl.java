package Service.Impl;

import DTO.SubjectDTO;
import Entity.Faculty;
import Entity.LopHocPhan;
import Entity.Subject;
import Repository.IFacultyRepository;
import Repository.ILopHocPhanRepository;
import Repository.ISubjectRepository;
import Service.ISubjectService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class SubjectServiceImpl implements ISubjectService {
    private final ISubjectRepository subjectRepository;
    private final IFacultyRepository facultyRepository;
    private final ILopHocPhanRepository lopHocPhanRepository;

    public SubjectServiceImpl(ISubjectRepository subjectRepository, IFacultyRepository facultyRepository,
                              ILopHocPhanRepository lopHocPhanRepository) {
        this.subjectRepository = subjectRepository;
        this.facultyRepository = facultyRepository;
        this.lopHocPhanRepository = lopHocPhanRepository;
    }

    @Override
    public List<SubjectDTO> findAll() {
        List<Subject> subjects = subjectRepository.findAll();
        List<SubjectDTO> result = new ArrayList<>();
        for (Subject subject: subjects){
            Faculty faculty = facultyRepository.findByID(subject.getFacultyID());
            if (Objects.isNull(faculty)) continue;

            SubjectDTO subjectDTO = new SubjectDTO(
                    subject.getId(),
                    subject.getName(),
                    subject.getSoTinChi(),
                    faculty.getName(),
                    subject.getDungChung()
            );
            result.add(subjectDTO);
        }
        return result;
    }

    @Override
    public boolean createSubject(SubjectDTO subjectDTO) {
        if (Objects.isNull(subjectDTO)) return false;
        if (Validate.isNullOrEmpty(subjectDTO.getId()) || Validate.hasComma(subjectDTO.getId()))
            return false;

        if (Objects.nonNull(subjectRepository.findByID(subjectDTO.getId()))) return false;

        if (Validate.isNullOrEmpty(subjectDTO.getName()) || Validate.hasComma(subjectDTO.getName()))
            return false;

        //subject name is unique
        if (Objects.nonNull(subjectRepository.findByName(subjectDTO.getName()))) return false;

        if (Validate.isNumberNuLL(subjectDTO.getSoTinChi()) || !Validate.isSoTinChi(subjectDTO.getSoTinChi()))
            return false;

        if (Validate.isNullOrEmpty(subjectDTO.getFacultyName()) || Validate.hasComma(subjectDTO.getFacultyName()))
            return false;

        Faculty faculty = facultyRepository.findByName(subjectDTO.getFacultyName());
        if (Objects.isNull(faculty)) return false;

        if (!Validate.isDungChung(subjectDTO.getDungChung())) return false;

        subjectRepository.save(new Subject(
                subjectDTO.getId(),
                subjectDTO.getName(),
                subjectDTO.getSoTinChi(),
                faculty.getId(),
                subjectDTO.getDungChung()
        ));
        return true;
    }

    @Override
    public SubjectDTO findByID(String subjectID) {
        Subject subject = subjectRepository.findByID(subjectID);
        if (Objects.isNull(subject)) return null;

        Faculty faculty = facultyRepository.findByID(subject.getFacultyID());
        if (Objects.isNull(faculty)) return null;

        return new SubjectDTO(
                subject.getId(),
                subject.getName(),
                subject.getSoTinChi(),
                faculty.getName(),
                subject.getDungChung()
        );
    }

    @Override
    public boolean updateSubject(SubjectDTO subjectDTO) {
        if (Objects.isNull(subjectDTO)) return false;
        if (Validate.isNullOrEmpty(subjectDTO.getId())) return false;

        Subject subject = subjectRepository.findByID(subjectDTO.getId());
        if (Objects.isNull(subject)) return false;

        Faculty faculty = null;
        if (!Validate.isNullOrEmpty(subjectDTO.getFacultyName())){
            if (Validate.hasComma(subjectDTO.getFacultyName())){
                return false;
            }
            faculty = facultyRepository.findByName(subjectDTO.getFacultyName());
        }

        if (Objects.isNull(faculty)) return false;

        if (Validate.isNullOrEmpty(subjectDTO.getName()) || Validate.hasComma(subjectDTO.getName())){
            return false;
        }

        Subject sameName = subjectRepository.findByName(subjectDTO.getName());
        if (Objects.nonNull(sameName) && !sameName.getId().equals(subjectDTO.getId()))
            return false;

        if (!Validate.isSoTinChi(subjectDTO.getSoTinChi()))
            return false;

        if (!Validate.isDungChung(subjectDTO.getDungChung()))
            return false;

        subject.setName(subjectDTO.getName());
        subject.setSoTinChi(subjectDTO.getSoTinChi());
        subject.setFacultyID(faculty.getId());
        subject.setDungChung(subjectDTO.getDungChung());
        subjectRepository.save(subject);
        return true;
    }

    @Override
    public int deleteSubject(String subjectID) {
        Subject subject = subjectRepository.findByID(subjectID);
        if (Objects.isNull(subject)) return 1;

        //Chặn xóa nếu môn còn lớp học phần (giữ lịch sử điểm)
        for (LopHocPhan lopHocPhan: lopHocPhanRepository.findAll()){
            if (subjectID.equals(lopHocPhan.getSubjectID())) return 2;
        }

        if(subjectRepository.deleteSubject(subjectID))
            return 3;
        return 4;
    }
}
