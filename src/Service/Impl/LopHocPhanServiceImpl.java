package Service.Impl;

import DTO.LopHocPhanDTO;
import Entity.Lecturer;
import Entity.LopHocPhan;
import Entity.Semester;
import Entity.Subject;
import Enums.PersonStatus;
import Enums.SemesterStatus;
import Repository.*;
import Service.ILopHocPhanService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LopHocPhanServiceImpl implements ILopHocPhanService {
    private final ILopHocPhanRepository lopHocPhanRepository;
    private final ISubjectRepository subjectRepository;
    private final ISemesterRepository semesterRepository;
    private final ILecturerRepository lecturerRepository;
    private final IRegisterCourseRepository registerCourseRepository;

    public LopHocPhanServiceImpl(ILopHocPhanRepository lopHocPhanRepository, ILecturerRepository lecturerRepository,
                                 ISemesterRepository semesterRepository, ISubjectRepository subjectRepository,
                                 IRegisterCourseRepository registerCourseRepository) {
        this.lopHocPhanRepository = lopHocPhanRepository;
        this.semesterRepository = semesterRepository;
        this.subjectRepository = subjectRepository;
        this.lecturerRepository = lecturerRepository;
        this.registerCourseRepository = registerCourseRepository;
    }

    @Override
    public List<LopHocPhanDTO> findBySemesterName(String semesterName) {
        if (Validate.isNullOrEmpty(semesterName) || Validate.hasComma(semesterName)) return null;
        Semester semester = semesterRepository.findByName(semesterName);
        if (Objects.isNull(semester)) return null;

        return findBySemester(semester);
    }

    @Override
    public List<LopHocPhanDTO> findOpenForRegistration() {
        //Tối đa một học kỳ ở MO_DANG_KY
        for (Semester semester: semesterRepository.findAll().values()){
            if (SemesterStatus.MO_DANG_KY.equals(semester.getStatus()))
                return findBySemester(semester);
        }
        return null;
    }

    //Các lớp của một học kỳ, kèm số tín chỉ và sĩ số hiện tại (số bản ghi đăng ký)
    @Override
    public List<LopHocPhanDTO> findByLecturerAndSemesterName(String lecturerID, String semesterName) {
        List<LopHocPhanDTO> lopHocPhanDTOS = findBySemesterName(semesterName);
        if (Objects.isNull(lopHocPhanDTOS)) return null;

        List<LopHocPhanDTO> result = new ArrayList<>();
        for (LopHocPhanDTO lopHocPhanDTO : lopHocPhanDTOS) {
            if (lopHocPhanDTO.getLecturerID().equals(lecturerID)) result.add(lopHocPhanDTO);
        }
        return result;
    }

    private List<LopHocPhanDTO> findBySemester(Semester semester) {
        List<LopHocPhanDTO> lopHocPhanDTOS = new ArrayList<>();
        for (LopHocPhan lopHocPhan: lopHocPhanRepository.findBySemesterID(semester.getId())){
            Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
            Lecturer lecturer = lecturerRepository.findByID(lopHocPhan.getLecturerID());
            if (Objects.isNull(subject) || Objects.isNull(lecturer))
                continue;

            LopHocPhanDTO lopHocPhanDTO = new LopHocPhanDTO(
                    lopHocPhan.getId(),
                    subject.getName(),
                    semester.getName(),
                    lopHocPhan.getLecturerID(),
                    lecturer.getFullName(),
                    lopHocPhan.getSoSiToiDa()
            );
            lopHocPhanDTO.setSoTinChi(subject.getSoTinChi());
            lopHocPhanDTO.setSiSoHienTai(registerCourseRepository.findByLopHocPhanID(lopHocPhan.getId()).size());
            lopHocPhanDTOS.add(lopHocPhanDTO);
        }
        return lopHocPhanDTOS;
    }

    @Override
    public boolean assignLecturer(String lopHocPhanID, String lecturerID) {
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return false;

        if (Validate.isNullOrEmpty(lecturerID) || Validate.hasComma(lecturerID)) return false;

        if (!isValidLecturerAndSize(lecturerID, lopHocPhan.getSoSiToiDa())) return false;

        lopHocPhan.setLecturerID(lecturerID);
        lopHocPhanRepository.save(lopHocPhan);
        return true;
    }

    @Override
    public boolean setSoSiToiDa(String lopHocPhanID, int soSiToiDa) {
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return false;

        if (soSiToiDa <= 0 || soSiToiDa > 150) return false;

        if (soSiToiDa < registerCourseRepository.findByLopHocPhanID(lopHocPhanID).size()) return false;

        lopHocPhan.setSoSiToiDa(soSiToiDa);
        lopHocPhanRepository.save(lopHocPhan);
        return true;
    }

    private boolean isValidLecturerAndSize(String lecturerID, int soSiToiDa) {
        Lecturer lecturer = lecturerRepository.findByID(lecturerID);
        if (Objects.isNull(lecturer)) return false;
        if (PersonStatus.DA_XOA.equals(lecturer.getStatus())) return false;
        return soSiToiDa > 0 && soSiToiDa <= 150;
    }


    private boolean canOpenClass(Semester semester) {
        return SemesterStatus.CHUA_MO.equals(semester.getStatus())
                || SemesterStatus.MO_DANG_KY.equals(semester.getStatus());
    }


    private String generateLopHocPhanID() {
        int max = 0;
        for (LopHocPhan lopHocPhan : lopHocPhanRepository.findAll()) {
            String id = lopHocPhan.getId();
            if (id.startsWith("LHP")) {
                try {
                    int number = Integer.parseInt(id.substring(3));
                    if (number > max) max = number;
                } catch (NumberFormatException e) {

                }
            }
        }
        return String.format("LHP%03d", max + 1);
    }

    @Override
    public boolean createLopHocPhan(LopHocPhanDTO lopHocPhanDTO) {
        if (Validate.isNullOrEmpty(lopHocPhanDTO.getSubjectName())
                || Validate.hasComma(lopHocPhanDTO.getSubjectName()))
            return false;
        Subject subject = subjectRepository.findByName(lopHocPhanDTO.getSubjectName());
        if (Objects.isNull(subject)) return false;

        if (Validate.isNullOrEmpty(lopHocPhanDTO.getSemesterName())
                || Validate.hasComma(lopHocPhanDTO.getSemesterName()))
            return false;
        Semester semester = semesterRepository.findByName(lopHocPhanDTO.getSemesterName());
        if (Objects.isNull(semester)) return false;

        if (Validate.isNullOrEmpty(lopHocPhanDTO.getLecturerID()) || Validate.hasComma(lopHocPhanDTO.getLecturerID()))
            return false;

        if (!canOpenClass(semester)) return false;

        if (!isValidLecturerAndSize(lopHocPhanDTO.getLecturerID(), lopHocPhanDTO.getSoSiToiDa())) return false;

        String newID = generateLopHocPhanID();
        lopHocPhanDTO.setId(newID);

        LopHocPhan lopHocPhan = new LopHocPhan(
                newID,
                subject.getId(),
                semester.getId(),
                lopHocPhanDTO.getLecturerID(),
                lopHocPhanDTO.getSoSiToiDa()
        );
        lopHocPhanRepository.save(lopHocPhan);
        return true;
    }

    @Override
    public LopHocPhanDTO findByID(String lopHocPhanID) {
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return null;

        if (Validate.isNullOrEmpty(lopHocPhan.getSubjectID()))
            return null;
        Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
        if (Objects.isNull(subject)) return null;

        if (Validate.isNullOrEmpty(lopHocPhan.getSemesterID()))
            return null;
        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(semester)) return null;

        if (Validate.isNullOrEmpty(lopHocPhan.getLecturerID()))
            return null;
        Lecturer lecturer = lecturerRepository.findByID(lopHocPhan.getLecturerID());
        if (Objects.isNull(lecturer)) return null;

        return new LopHocPhanDTO(
                lopHocPhan.getId(),
                subject.getName(),
                semester.getName(),
                lopHocPhan.getLecturerID(),
                lecturer.getFullName(),
                lopHocPhan.getSoSiToiDa()
        );
    }

    @Override
    public int deleteLopHocPhan(String lopHocPhanID) {
        if (Objects.isNull(lopHocPhanRepository.findByID(lopHocPhanID))) return 1;
        if (!registerCourseRepository.findByLopHocPhanID(lopHocPhanID).isEmpty()) return 2;
        if (lopHocPhanRepository.deleteLopHocPhan(lopHocPhanID)) return 3;
        return 4;
    }
}
