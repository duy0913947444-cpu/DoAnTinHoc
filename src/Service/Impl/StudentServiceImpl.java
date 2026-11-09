package Service.Impl;

import DTO.LopSinhHoatDTO;
import DTO.StudentDTO;
import Entity.Account;
import Entity.LopSinhHoat;
import Entity.Student;
import Enums.Gender;
import Enums.Role;
import Enums.Status;
import Repository.IAccountRepository;
import Repository.ILopSinhHoatRepository;
import Repository.IStudentRepository;
import Service.IStudentService;
import Utils.GeneratePasswordUtil;
import Utils.Validate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Objects;

public class StudentServiceImpl implements IStudentService {
    private final IStudentRepository studentRepository;
    private final ILopSinhHoatRepository lopSinhHoatRepository;
    private final IAccountRepository accountRepository;

    public StudentServiceImpl(IStudentRepository studentRepository, ILopSinhHoatRepository lopSinhHoatRepository,
                              IAccountRepository accountRepository) {
        this.studentRepository = studentRepository;
        this.lopSinhHoatRepository = lopSinhHoatRepository;
        this.accountRepository = accountRepository;
    }


    @Override
    public ArrayList<StudentDTO> findAll() {
        LinkedHashMap<String, Student> students = studentRepository.findAll();
        ArrayList<StudentDTO> result = new ArrayList<>();
        for (Student student: students.values()){
            LopSinhHoat lopSinhHoat = lopSinhHoatRepository.findLopSinhHoatByID(student.getLop_sinh_hoat_id());
            if (Objects.isNull(lopSinhHoat)) continue;
            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(student.getId());
            studentDTO.setFullName(student.getFullName());
            studentDTO.setDOB(student.getDOB());
            studentDTO.setGender(student.getGender());
            studentDTO.setEmail(student.getEmail());
            studentDTO.setPhoneNumber(student.getPhoneNumber());
            studentDTO.setLopSinhHoatName(lopSinhHoat.getName());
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
        if (Objects.isNull(studentDTO.getDOB()) || Objects.isNull(studentDTO.getGender())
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
    private void createAccount(Student student){
        String salt = GeneratePasswordUtil.generateSalt();
        Account account = new Account(student.getId(),
                GeneratePasswordUtil.hashPassword(student.getId(), salt),
                Role.SINH_VIEN, Status.HOAT_DONG);
        account.setSalt(salt);
        accountRepository.save(account);
    }
}
