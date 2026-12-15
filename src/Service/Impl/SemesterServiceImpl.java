package Service.Impl;

import Entity.Faculty;
import Entity.LopHocPhan;
import Entity.RegisterCourse;
import Entity.Student;
import Entity.Semester;
import Enums.PersonStatus;
import Enums.SemesterStatus;
import Repository.ILopHocPhanRepository;
import Repository.IRegisterCourseRepository;
import Repository.ISemesterRepository;
import Repository.IStudentRepository;
import Repository.Impl.SemesterRepositoryImpl;
import Service.ISemsterService;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

public class SemesterServiceImpl implements ISemsterService {
    private final ISemesterRepository semesterRepository;
    private final ILopHocPhanRepository lopHocPhanRepository;
    private final IRegisterCourseRepository registerCourseRepository;
    private final IStudentRepository studentRepository;

    public SemesterServiceImpl(ISemesterRepository semesterRepository, ILopHocPhanRepository lopHocPhanRepository,
                               IRegisterCourseRepository registerCourseRepository,
                               IStudentRepository studentRepository) {
        this.semesterRepository = semesterRepository;
        this.lopHocPhanRepository = lopHocPhanRepository;
        this.registerCourseRepository = registerCourseRepository;
        this.studentRepository = studentRepository;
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
    public boolean createSemester(Semester semester) {
        if (Objects.isNull(semester)) return false;
        if (Validate.isNullOrEmpty(semester.getId()) || Validate.hasComma(semester.getId()))
            return false;
        if (!Validate.isSemesterID(semester.getId())) return false;

        if (Objects.nonNull(semesterRepository.findByID(semester.getId()))) return false;

        if (Validate.isNullOrEmpty(semester.getName()) || Validate.hasComma(semester.getName()))
            return false;

        //Semester name is unique
        if (Objects.nonNull(semesterRepository.findByName(semester.getName()))) return false;

        if (Objects.isNull(semester.getDateStart()))
            return false;

        if (Objects.isNull(semester.getDateFinish()) || !semester.getDateFinish().isAfter(semester.getDateStart()))
            return false;

        semester.setStatus(SemesterStatus.CHUA_MO);

        semesterRepository.save(semester);
        return true;
    }

    @Override
    public Semester findByID(String semesterID) {
        return semesterRepository.findByID(semesterID);
    }

    @Override
    public boolean updateSemester(Semester semester) {
        Semester semesterDB = semesterRepository.findByID(semester.getId());
        if (Objects.isNull(semesterDB)) return false;

        if (Validate.isNullOrEmpty(semester.getName()) || Validate.hasComma(semester.getName()))
            return false;
        //Tên học kỳ không trùng với học kỳ khác
        Semester sameName = semesterRepository.findByName(semester.getName());
        if (Objects.nonNull(sameName) && !sameName.getId().equals(semesterDB.getId())) return false;

        if (Objects.isNull(semester.getDateStart()) || Objects.isNull(semester.getDateFinish())
                || !semester.getDateFinish().isAfter(semester.getDateStart()))
            return false;

        semesterDB.setName(semester.getName());
        semesterDB.setDateStart(semester.getDateStart());
        semesterDB.setDateFinish(semester.getDateFinish());
        semesterRepository.save(semesterDB);
        return true;
    }


    @Override
    public int changeStatus(String semesterID) {
        Semester semester = semesterRepository.findByID(semesterID);
        if (Objects.isNull(semester)) return 1;

        if(semesterRepository.findByStatus(semester).isEmpty()){
            return 5;
        }
        SemesterStatus next = nextStatus(semester.getStatus());
        if (Objects.isNull(next)) return 2;

        //Tối đa một học kỳ ở MO_DANG_KY
        if (SemesterStatus.MO_DANG_KY.equals(next)) {
            for (Semester other : semesterRepository.findAll().values()) {
                if (SemesterStatus.MO_DANG_KY.equals(other.getStatus())) return 3;
            }
        }

        semester.setStatus(next);
        semesterRepository.save(semester);
        return 4;
    }

    private SemesterStatus nextStatus(SemesterStatus current) {
        switch (current) {
            case CHUA_MO:
                return SemesterStatus.MO_DANG_KY;
            case MO_DANG_KY:
                return SemesterStatus.DANG_HOC;
            case DANG_HOC:
                return SemesterStatus.DA_KET_THUC;
            default:
                return null;
        }
    }

    //Mã lớp học phần -> số sinh viên còn thiếu ít nhất một cột điểm (không tính sinh viên đã xóa mềm)
    @Override
    public LinkedHashMap<String, Integer> findLopHocPhanMissingScore(String semesterID) {
        LinkedHashMap<String, Integer> result = new LinkedHashMap<>();
        for (LopHocPhan lopHocPhan: lopHocPhanRepository.findBySemesterID(semesterID)){
            int soThieu = 0;
            for (RegisterCourse registerCourse: registerCourseRepository.findByLopHocPhanID(lopHocPhan.getId())){
                Student student = studentRepository.findByID(registerCourse.getStudentID());
                if (Objects.isNull(student) || PersonStatus.DA_XOA.equals(student.getPersonStatus())) continue;
                if (Objects.isNull(registerCourse.getDiemChuyenCan()) || Objects.isNull(registerCourse.getDiemGiuaKy())
                        || Objects.isNull(registerCourse.getDiemCuoiKy())) soThieu++;
            }
            if (soThieu > 0) result.put(lopHocPhan.getId(), soThieu);
        }
        return result;
    }
}
