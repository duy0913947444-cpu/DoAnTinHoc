package Service.Impl;

import DTO.StudentDTO;
import Entity.*;
import Enums.PersonStatus;
import Enums.Role;
import Enums.SemesterStatus;
import Enums.Status;
import Repository.*;
import Service.IStudentService;
import Utils.GeneratePasswordUtil;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class StudentServiceImpl implements IStudentService {
    private final IStudentRepository studentRepository;
    private final ILopSinhHoatRepository lopSinhHoatRepository;
    private final IAccountRepository accountRepository;
    private final IFacultyRepository facultyRepository;
    private final IRegisterCourseRepository registerCourseRepository;
    private final ILopHocPhanRepository lopHocPhanRepository;
    private final ISemesterRepository semesterRepository;

    public StudentServiceImpl(IStudentRepository studentRepository, ILopSinhHoatRepository lopSinhHoatRepository,
                              IAccountRepository accountRepository, IFacultyRepository facultyRepository,
                              IRegisterCourseRepository registerCourseRepository,
                              ILopHocPhanRepository lopHocPhanRepository, ISemesterRepository semesterRepository) {
        this.studentRepository = studentRepository;
        this.lopSinhHoatRepository = lopSinhHoatRepository;
        this.accountRepository = accountRepository;
        this.facultyRepository = facultyRepository;
        this.registerCourseRepository = registerCourseRepository;
        this.lopHocPhanRepository = lopHocPhanRepository;
        this.semesterRepository = semesterRepository;
    }


    @Override
    public ArrayList<StudentDTO> findAll() {
        LinkedHashMap<String, Student> students = studentRepository.findAll();
        ArrayList<StudentDTO> result = new ArrayList<>();
        for (Student student: students.values()){
            LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(student.getLop_sinh_hoat_id());
            if (Objects.isNull(lopSinhHoat)) continue;
            Faculty faculty = facultyRepository.findByID(lopSinhHoat.getFacultyID());
            if (Objects.isNull(faculty)) continue;
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setDOB(student.getDOB());
            studentDTO.setGender(student.getGender());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setPhoneNumber(student.getPhoneNumber());
            studentDTO.setLopSinhHoatName(lopSinhHoat.getName());
            studentDTO.setFacultyName(faculty.getName());
            studentDTO.setPersonStatus(student.getPersonStatus());
            result.add(studentDTO);
        }
        return result;
    }

    @Override
    public boolean createStudent(StudentDTO studentDTO) {
        if (Objects.nonNull(accountRepository.findByName(studentDTO.getId()))) return false;
        if (Validate.isNullOrEmpty(studentDTO.getId()) || Validate.hasComma(studentDTO.getId()))
            return false;

        if (Objects.nonNull(studentRepository.findByID(studentDTO.getId()))) return false;

        LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByName(studentDTO.getLopSinhHoatName());
        if (Objects.isNull(lopSinhHoat)) return false;

        if (Validate.isNullOrEmpty(studentDTO.getFullName()) || Validate.hasComma(studentDTO.getFullName()))
            return false;
        if (Validate.isNullOrEmpty(studentDTO.getEmail()) || Validate.hasComma(studentDTO.getEmail())
                ||!Validate.isEmail(studentDTO.getEmail())) return false;
        if (!Validate.isValidBirthDate(studentDTO.getDOB()) || Objects.isNull(studentDTO.getGender())
                || !Validate.isPhone(studentDTO.getPhoneNumber())) return false;

        Student student = new Student();
        student.setId(studentDTO.getId());
        student.setFullName(studentDTO.getFullName());
        student.setDOB(studentDTO.getDOB());
        student.setGender(studentDTO.getGender());
        student.setEmail(studentDTO.getEmail());
        student.setPhoneNumber(studentDTO.getPhoneNumber());
        student.setLop_sinh_hoat_id(lopSinhHoat.getId());
        student.setPersonStatus(studentDTO.getPersonStatus());

        //Create student and create account at the same time
        createAccount(student);
        studentRepository.save(student);
        return true;
    }

    @Override
    public StudentDTO findByID(String studentID) {
        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student)) return null;

        LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(student.getLop_sinh_hoat_id());
        if (Objects.isNull(lopSinhHoat)) return null;

        Faculty faculty = facultyRepository.findByID(lopSinhHoat.getFacultyID());
        if (Objects.isNull(faculty)) return null;

        return new StudentDTO(student.getId(), student.getFullName(), student.getDOB(),
                student.getGender(), student.getEmail(), student.getPhoneNumber(),
                lopSinhHoat.getName(), faculty.getName(), student.getPersonStatus());
    }

    @Override
    public boolean updateStudent(StudentDTO studentDTO) {
        if (Objects.isNull(studentDTO)) return false;

        Student student = studentRepository.findByID(studentDTO.getId());
        if (Objects.isNull(student)) return false;

        LopSinhHoat lopSinhHoat = null;
        if (!Validate.isNullOrEmpty(studentDTO.getLopSinhHoatName())){
            if (Validate.hasComma(studentDTO.getLopSinhHoatName())){
                return false;
            }
            lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByName(studentDTO.getLopSinhHoatName());
        }

        if (Objects.isNull(lopSinhHoat)) return false;

        if (Validate.isNullOrEmpty(studentDTO.getFullName()) || Validate.hasComma(studentDTO.getFullName())){
            return false;
        }

        if(!Validate.isValidBirthDate(studentDTO.getDOB()))
            return false;

        if (Validate.isNullOrEmpty(studentDTO.getEmail()) || Validate.hasComma(studentDTO.getEmail())
                || !Validate.isEmail(studentDTO.getEmail())){
            return false;
        }

        if (!Validate.isPhone(studentDTO.getPhoneNumber()))
            return false;

        if (Objects.isNull(studentDTO.getGender()))
            return false;

        student.setLop_sinh_hoat_id(lopSinhHoat.getId());
        student.setFullName(studentDTO.getFullName());
        student.setDOB(studentDTO.getDOB());
        student.setEmail(studentDTO.getEmail());
        student.setPhoneNumber(studentDTO.getPhoneNumber());
        student.setGender(studentDTO.getGender());
        studentRepository.save(student);
        return true;
    }

    @Override
    public int deleteByID(String studentID) {
        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student)) return 1;
        if (PersonStatus.DA_XOA.equals(student.getPersonStatus())) return 4;
        Account account = accountRepository.findByName(studentID);
        if (Objects.isNull(account)) return 4;


        //để nếu lỗi giữa chừng thì sinh viên vẫn chưa bị xóa và admin xóa lại được
        for (RegisterCourse registerCourse: findRegistrationsToDelete(studentID)){
            registerCourseRepository.deleteRegisterCourse(registerCourse.getStudentID(),
                    registerCourse.getLopHocPhanID());
        }

        account.setStatus(Status.BI_KHOA);
        accountRepository.save(account);

        student.setPersonStatus(PersonStatus.DA_XOA);
        studentRepository.save(student);
        return 3;
    }

    @Override
    public int countRegistrationsToDelete(String studentID) {
        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student)) return -1;
        return findRegistrationsToDelete(studentID).size();
    }

    //giữ bản ghi có ít nhất một cột điểm và mọi bản ghi của học kỳ DA_KET_THUC
    private List<RegisterCourse> findRegistrationsToDelete(String studentID) {
        List<RegisterCourse> result = new ArrayList<>();
        for (RegisterCourse registerCourse: registerCourseRepository.findByStudentID(studentID)){
            if (!registerCourse.hasNoScore()) continue;

            LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(registerCourse.getLopHocPhanID());
            if (Objects.isNull(lopHocPhan)) continue;
            Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
            if (Objects.isNull(semester)) continue;

            if (SemesterStatus.MO_DANG_KY.equals(semester.getStatus())
                    || SemesterStatus.DANG_HOC.equals(semester.getStatus())){
                result.add(registerCourse);
            }
        }
        return result;
    }

    //Mã trùng hoặc họ tên chứa từ khóa, không phân biệt hoa thường
    @Override
    public ArrayList<StudentDTO> search(String keyword) {
        ArrayList<StudentDTO> result = new ArrayList<>();
        if (Validate.isNullOrEmpty(keyword)) return result;
        String lowerKeyword = keyword.toLowerCase();
        for (StudentDTO studentDTO: findAll()){
            if (studentDTO.getId().equalsIgnoreCase(keyword)
                    || studentDTO.getFullName().toLowerCase().contains(lowerKeyword)){
                result.add(studentDTO);
            }
        }
        return result;
    }

    @Override
    public ArrayList<StudentDTO> findByLopSinhHoatName(String lopSinhHoatName) {
        LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByName(lopSinhHoatName);
        if (Objects.isNull(lopSinhHoat)) return null;

        ArrayList<StudentDTO> result = new ArrayList<>();
        for (StudentDTO studentDTO: findAll()){
            if (lopSinhHoat.getName().equals(studentDTO.getLopSinhHoatName())) result.add(studentDTO);
        }
        return result;
    }

    @Override
    public ArrayList<StudentDTO> findByFacultyName(String facultyName) {
        Faculty faculty = facultyRepository.findByName(facultyName);
        if (Objects.isNull(faculty)) return null;

        ArrayList<StudentDTO> result = new ArrayList<>();
        for (StudentDTO studentDTO: findAll()){
            if (faculty.getName().equals(studentDTO.getFacultyName())) result.add(studentDTO);
        }
        return result;
    }

    private void createAccount(Student student){
        String salt = GeneratePasswordUtil.generateSalt();
        Account account = new Account(student.getId(),
                GeneratePasswordUtil.hashPassword(student.getId(), salt),
                Role.SINH_VIEN, Status.HOAT_DONG);
        account.setSalt(salt);
        accountRepository.save(account);
    }
}
