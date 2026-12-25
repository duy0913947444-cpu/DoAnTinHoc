package Service.Impl;

import DTO.LecturerDTO;
import Entity.Account;
import Entity.Faculty;
import Entity.Lecturer;
import Entity.LopHocPhan;
import Entity.Semester;
import Enums.PersonStatus;
import Enums.Role;
import Enums.SemesterStatus;
import Enums.Status;
import Repository.IAccountRepository;
import Repository.IFacultyRepository;
import Repository.ILecturerRepository;
import Repository.ILopHocPhanRepository;
import Repository.ISemesterRepository;
import Service.ILecturerService;
import Utils.GeneratePasswordUtil;
import Utils.Validate;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class LecturerServiceImpl implements ILecturerService {
    private final ILecturerRepository lecturerRepository;
    private final IFacultyRepository facultyRepository;
    private final IAccountRepository accountRepository;
    private final ILopHocPhanRepository lopHocPhanRepository;
    private final ISemesterRepository semesterRepository;

    public LecturerServiceImpl(ILecturerRepository lecturerRepository, IFacultyRepository facultyRepository,
                               IAccountRepository accountRepository, ILopHocPhanRepository lopHocPhanRepository,
                               ISemesterRepository semesterRepository) {
        this.lecturerRepository = lecturerRepository;
        this.facultyRepository = facultyRepository;
        this.accountRepository = accountRepository;
        this.lopHocPhanRepository = lopHocPhanRepository;
        this.semesterRepository = semesterRepository;
    }
    @Override
    public ArrayList<LecturerDTO> findAll() {
        LinkedHashMap<String, Lecturer> lecturers = lecturerRepository.findAll();
        ArrayList<LecturerDTO> result = new ArrayList<>();
        for (Lecturer lecturer: lecturers.values()){
            Faculty faculty = facultyRepository.findByID(lecturer.getFacultyID());
            if (Objects.isNull(faculty)) continue;
            LecturerDTO lecturerDTO = new LecturerDTO();
            lecturerDTO.setId(lecturer.getId());
            lecturerDTO.setFullName(lecturer.getFullName());
            lecturerDTO.setDOB(lecturer.getDOB());
            lecturerDTO.setGender(lecturer.getGender());
            lecturerDTO.setEmail(lecturer.getEmail());
            lecturerDTO.setPhoneNumber(lecturer.getPhoneNumber());
            lecturerDTO.setFacultyName(faculty.getName());
            lecturerDTO.setStatus(lecturer.getStatus());
            result.add(lecturerDTO);
        }
        return result;
    }

    @Override
    public boolean createLecturer(LecturerDTO lecturerDTO) {
        if (Objects.nonNull(accountRepository.findByName(lecturerDTO.getId()))) return false;

        if (Validate.isNullOrEmpty(lecturerDTO.getId()) || Validate.hasComma(lecturerDTO.getId()))
            return false;

        if (Objects.nonNull(lecturerRepository.findByID(lecturerDTO.getId()))) return false;

        Faculty faculty = facultyRepository.findByName(lecturerDTO.getFacultyName());
        if (Objects.isNull(faculty)) return false;

        if (Validate.isNullOrEmpty(lecturerDTO.getFullName()) || Validate.hasComma(lecturerDTO.getFullName()))
            return false;
        if (Validate.isNullOrEmpty(lecturerDTO.getEmail()) || Validate.hasComma(lecturerDTO.getEmail())
                ||!Validate.isEmail(lecturerDTO.getEmail())) return false;
        if (!Validate.isValidBirthDate(lecturerDTO.getDOB()) || Objects.isNull(lecturerDTO.getGender())
                || !Validate.isPhone(lecturerDTO.getPhoneNumber())) return false;

        Lecturer lecturer = new Lecturer();
        lecturer.setId(lecturerDTO.getId());
        lecturer.setFullName(lecturerDTO.getFullName());
        lecturer.setDOB(lecturerDTO.getDOB());
        lecturer.setGender(lecturerDTO.getGender());
        lecturer.setEmail(lecturerDTO.getEmail());
        lecturer.setPhoneNumber(lecturerDTO.getPhoneNumber());
        lecturer.setFacultyID(faculty.getId());
        lecturer.setStatus(lecturerDTO.getStatus());

        //Create lecturer and create account at the same time
        createAccount(lecturer);
        lecturerRepository.save(lecturer);
        return true;
    }

    @Override
    public LecturerDTO findByID(String lecturerID) {
        Lecturer lecturer = lecturerRepository.findByID(lecturerID);
        if (Objects.isNull(lecturer)) return null;

        Faculty faculty = facultyRepository.findByID(lecturer.getFacultyID());
        if (Objects.isNull(faculty)) return null;

        return new LecturerDTO(lecturer.getId(), lecturer.getFullName(), lecturer.getDOB(),
                lecturer.getGender(), lecturer.getEmail(), lecturer.getPhoneNumber(),
                faculty.getName(), lecturer.getStatus());
    }

    @Override
    public boolean updateLecturer(LecturerDTO lecturerDTO) {
        if (Objects.isNull(lecturerDTO)) return false;
        Lecturer lecturer = lecturerRepository.findByID(lecturerDTO.getId());
        if (Objects.isNull(lecturer)) return false;

        Faculty faculty = null;
        if (!Validate.isNullOrEmpty(lecturerDTO.getFacultyName())){
            if (Validate.hasComma(lecturerDTO.getFacultyName())){
                return false;
            }
            faculty = facultyRepository.findByName(lecturerDTO.getFacultyName());
        }

        if (Objects.isNull(faculty)) return false;

        if (Validate.isNullOrEmpty(lecturerDTO.getFullName()) || Validate.hasComma(lecturerDTO.getFullName())){
            return false;
        }

        if(!Validate.isValidBirthDate(lecturerDTO.getDOB()))
            return false;

        if (Validate.isNullOrEmpty(lecturerDTO.getEmail()) || Validate.hasComma(lecturerDTO.getEmail())
                || !Validate.isEmail(lecturerDTO.getEmail())){
            return false;
        }

        if (!Validate.isPhone(lecturerDTO.getPhoneNumber()))
            return false;

        if (Objects.isNull(lecturerDTO.getGender()))
            return false;

        lecturer.setFacultyID(faculty.getId());
        lecturer.setFullName(lecturerDTO.getFullName());
        lecturer.setDOB(lecturerDTO.getDOB());
        lecturer.setEmail(lecturerDTO.getEmail());
        lecturer.setPhoneNumber(lecturerDTO.getPhoneNumber());
        lecturer.setGender(lecturerDTO.getGender());
        lecturerRepository.save(lecturer);
        return true;
    }

    @Override
    public int deleteByID(String lecturerID) {
        Lecturer lecturer = lecturerRepository.findByID(lecturerID);
        if (Objects.isNull(lecturer)) return 1;

        if (PersonStatus.DA_XOA.equals(lecturer.getStatus())) return 4;

        //Chặn xóa nếu còn dạy lớp học phần chưa kết thúc, phải gán giảng viên khác trước
        for (LopHocPhan lopHocPhan: lopHocPhanRepository.findAll()){
            if (!lecturerID.equals(lopHocPhan.getLecturerID())) continue;
            Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
            if (Objects.nonNull(semester) && !SemesterStatus.DA_KET_THUC.equals(semester.getStatus())) return 2;
        }

        Account account = accountRepository.findByName(lecturerID);
        if (Objects.nonNull(account)) {
            account.setStatus(Status.BI_KHOA);
            accountRepository.save(account);
        }else{
            return 4;
        }
        lecturer.setStatus(PersonStatus.DA_XOA);
        lecturerRepository.save(lecturer);
        return 3;
    }

    @Override
    public List<LecturerDTO> findLecturerByName(String lecturerName) {
        LinkedHashMap<String, Lecturer> lecturers = lecturerRepository.findAll();
        ArrayList<LecturerDTO> result = new ArrayList<>();
        for (Lecturer lecturer: lecturers.values()){
            if (lecturer.getFullName().toLowerCase().contains(
                    lecturerName.trim().toLowerCase())){
                Faculty faculty = facultyRepository.findByID(lecturer.getFacultyID());
                if (Objects.isNull(faculty)) continue;
                LecturerDTO lecturerDTO = new LecturerDTO();
                lecturerDTO.setId(lecturer.getId());
                lecturerDTO.setFullName(lecturer.getFullName());
                lecturerDTO.setDOB(lecturer.getDOB());
                lecturerDTO.setGender(lecturer.getGender());
                lecturerDTO.setEmail(lecturer.getEmail());
                lecturerDTO.setPhoneNumber(lecturer.getPhoneNumber());
                lecturerDTO.setFacultyName(faculty.getName());
                lecturerDTO.setStatus(lecturer.getStatus());
                result.add(lecturerDTO);
            }
        }
        return result;
    }

    private void createAccount(Lecturer lecturer){
        String salt = GeneratePasswordUtil.generateSalt();
        Account account = new Account(lecturer.getId(),
                GeneratePasswordUtil.hashPassword(lecturer.getId(), salt),
                Role.GIANG_VIEN, Status.HOAT_DONG);
        account.setSalt(salt);
        accountRepository.save(account);
    }
}
