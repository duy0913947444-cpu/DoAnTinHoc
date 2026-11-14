package Service.Impl;

import DTO.RegisterCourseDTO;
import Entity.*;
import Enums.PersonStatus;
import Enums.SemesterStatus;
import Repository.*;
import Service.IRegisterCourseService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RegisterCourseServiceImpl implements IRegisterCourseService {
    private static final int MAX_TIN_CHI = 24;

    private final IRegisterCourseRepository registerCourseRepository;
    private final ILopHocPhanRepository lopHocPhanRepository;
    private final ISemesterRepository semesterRepository;
    private final ISubjectRepository subjectRepository;
    private final IStudentRepository studentRepository;
    private final ILopSinhHoatRepository lopSinhHoatRepository;

    public RegisterCourseServiceImpl(IRegisterCourseRepository registerCourseRepository,
                                     ILopHocPhanRepository lopHocPhanRepository, ISemesterRepository semesterRepository,
                                     ISubjectRepository subjectRepository, IStudentRepository studentRepository,
                                     ILopSinhHoatRepository lopSinhHoatRepository) {
        this.registerCourseRepository = registerCourseRepository;
        this.lopHocPhanRepository = lopHocPhanRepository;
        this.semesterRepository = semesterRepository;
        this.subjectRepository = subjectRepository;
        this.studentRepository = studentRepository;
        this.lopSinhHoatRepository = lopSinhHoatRepository;
    }


    @Override
    public int register(String studentID, String lopHocPhanID) {
        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student) || PersonStatus.DA_XOA.equals(student.getPersonStatus())) return 1;

        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return 2;
        Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
        if (Objects.isNull(subject)) return 2;

        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(semester) || !SemesterStatus.MO_DANG_KY.equals(semester.getStatus())) return 3;

        //Chưa đăng ký lớp này
        if (Objects.nonNull(registerCourseRepository.findByID(studentID, lopHocPhanID))) return 5;

        //Lớp còn chỗ
        if (registerCourseRepository.findByLopHocPhanID(lopHocPhanID).size() >= lopHocPhan.getSoSiToiDa()) return 4;

        //Chưa đăng ký lớp khác cùng môn trong học kỳ, đồng thời cộng tín chỉ đã đăng ký trong kỳ
        int tongTinChi = 0;
        for (RegisterCourse registerCourse: registerCourseRepository.findByStudentID(studentID)){
            LopHocPhan other = lopHocPhanRepository.findByID(registerCourse.getLopHocPhanID());
            if (Objects.isNull(other) || !semester.getId().equals(other.getSemesterID())) continue;

            if (subject.getId().equals(other.getSubjectID())) return 6;

            Subject otherSubject = subjectRepository.findByID(other.getSubjectID());
            if (Objects.nonNull(otherSubject)) tongTinChi += otherSubject.getSoTinChi();
        }

        //Môn dùng chung, hoặc khoa quản lý môn trùng khoa của sinh viên (qua lớp sinh hoạt)
        if (subject.getDungChung() != 1){
            LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(student.getLop_sinh_hoat_id());
            if (Objects.isNull(lopSinhHoat) || !subject.getFacultyID().equals(lopSinhHoat.getFacultyID())) return 7;
        }

        //Tổng tín chỉ trong kỳ sau khi đăng ký không quá 24
        if (tongTinChi + subject.getSoTinChi() > MAX_TIN_CHI) return 8;

        registerCourseRepository.save(new RegisterCourse(studentID, lopHocPhanID, null, null, null));
        return 9;
    }


    @Override
    public int cancel(String studentID, String lopHocPhanID) {
        RegisterCourse registerCourse = registerCourseRepository.findByID(studentID, lopHocPhanID);
        if (Objects.isNull(registerCourse)) return 1;

        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return 1;

        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(semester) || !SemesterStatus.MO_DANG_KY.equals(semester.getStatus())) return 2;

        if (!registerCourse.hasNoScore()) return 3;

        if (registerCourseRepository.deleteRegisterCourse(studentID, lopHocPhanID)) return 4;
        return 5;
    }

    @Override
    public List<RegisterCourseDTO> findByStudentAndSemesterName(String studentID, String semesterName) {
        if (Validate.isNullOrEmpty(semesterName) || Validate.hasComma(semesterName)) return null;
        Semester semester = semesterRepository.findByName(semesterName);
        if (Objects.isNull(semester)) return null;

        List<RegisterCourseDTO> result = new ArrayList<>();
        for (RegisterCourse registerCourse: registerCourseRepository.findByStudentID(studentID)){
            LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(registerCourse.getLopHocPhanID());
            if (Objects.isNull(lopHocPhan) || !semester.getId().equals(lopHocPhan.getSemesterID())) continue;
            Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
            if (Objects.isNull(subject)) continue;

            result.add(new RegisterCourseDTO(
                    studentID,
                    lopHocPhan.getId(),
                    subject.getName(),
                    subject.getSoTinChi(),
                    semester.getName(),
                    registerCourse.getDiemChuyenCan(),
                    registerCourse.getDiemGiuaKy(),
                    registerCourse.getDiemCuoiKy()
            ));
        }
        return result;
    }
}
