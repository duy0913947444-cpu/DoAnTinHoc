package Service.Impl;

import DTO.ClassStatisticDTO;
import DTO.CurrentUser;
import DTO.RegisterCourseDTO;
import DTO.TranscriptDTO;
import Entity.*;
import Enums.PersonStatus;
import Enums.Role;
import Enums.SemesterStatus;
import Repository.*;
import Service.IRegisterCourseService;
import Utils.ScoreUtil;
import Utils.Validate;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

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

        //Đăng ký roi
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
        if (Objects.isNull(semester) || !SemesterStatus.MO_DANG_KY.equals(semester.getStatus()))
            return 2;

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

    @Override
    public List<RegisterCourseDTO> findByLopHocPhanID(String lopHocPhanID, CurrentUser currentUser) {
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return null;
        //Giảng viên chỉ xem lớp mình dạy
        if (Role.GIANG_VIEN.equals(currentUser.getRole())
                && !currentUser.getUserName().equals(lopHocPhan.getLecturerID())) return null;

        Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(subject) || Objects.isNull(semester)) return null;

        List<RegisterCourseDTO> result = new ArrayList<>();
        for (RegisterCourse registerCourse: registerCourseRepository.findByLopHocPhanID(lopHocPhanID)){
            //Sinh viên đã xóa mềm không hiện trong danh sách nhập điểm
            Student student = studentRepository.findByID(registerCourse.getStudentID());
            if (Objects.isNull(student) || PersonStatus.DA_XOA.equals(student.getPersonStatus())) continue;

            RegisterCourseDTO registerCourseDTO = toScoreDTO(registerCourse, subject, semester);
            registerCourseDTO.setStudentName(student.getFullName());
            result.add(registerCourseDTO);
        }
        return result;
    }

    @Override
    public int updateScore(String studentID, String lopHocPhanID, BigDecimal diemChuyenCan, BigDecimal diemGiuaKy,
                           BigDecimal diemCuoiKy, CurrentUser currentUser) {
        RegisterCourse registerCourse = registerCourseRepository.findByID(studentID, lopHocPhanID);
        if (Objects.isNull(registerCourse)) return 1;
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return 1;
        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(semester)) return 1;

        int permission = checkScorePermission(lopHocPhan, semester, currentUser);
        if (permission != 6) return permission;

        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student) || PersonStatus.DA_XOA.equals(student.getPersonStatus())) return 4;

        if (!isValidScore(diemChuyenCan) || !isValidScore(diemGiuaKy) || !isValidScore(diemCuoiKy)) return 5;

        registerCourseRepository.save(new RegisterCourse(studentID, lopHocPhanID, diemChuyenCan, diemGiuaKy,
                diemCuoiKy));
        return 6;
    }

    @Override
    public TranscriptDTO findTranscript(String studentID, String semesterName) {
        Student student = studentRepository.findByID(studentID);
        if (Objects.isNull(student)) return null;
        if (Validate.isNullOrEmpty(semesterName) || Validate.hasComma(semesterName)) return null;
        Semester semester = semesterRepository.findByName(semesterName);
        if (Objects.isNull(semester)) return null;

        List<RegisterCourseDTO> rows = new ArrayList<>();
        int tongTinChiDangKy = 0;
        int tinChiGpaHocKy = 0;
        BigDecimal tongDiemHocKy = BigDecimal.ZERO;

        //Mỗi môn lấy điểm thang 4 cao nhất trong các lần học tính đến hết học kỳ đang xem
        LinkedHashMap<String, BigDecimal> maxThang4 = new LinkedHashMap<>();
        Set<String> monDat = new HashSet<>();

        for (RegisterCourse registerCourse: registerCourseRepository.findByStudentID(studentID)){
            LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(registerCourse.getLopHocPhanID());
            if (Objects.isNull(lopHocPhan)) continue;
            Semester otherSemester = semesterRepository.findByID(lopHocPhan.getSemesterID());
            Subject subject = subjectRepository.findByID(lopHocPhan.getSubjectID());
            if (Objects.isNull(otherSemester) || Objects.isNull(subject)) continue;

            BigDecimal tongKet = ScoreUtil.tongKet(registerCourse);
            BigDecimal thang4 = ScoreUtil.thang4(tongKet);

            //Dòng của học kỳ đang xem
            if (semester.getId().equals(otherSemester.getId())){
                rows.add(toScoreDTO(registerCourse, subject, otherSemester));
                tongTinChiDangKy += subject.getSoTinChi();
                if (Objects.nonNull(thang4)){
                    tongDiemHocKy = tongDiemHocKy.add(thang4.multiply(new BigDecimal(subject.getSoTinChi())));
                    tinChiGpaHocKy += subject.getSoTinChi();
                }
            }

            //Tích lũy: bỏ học kỳ bắt đầu sau học kỳ đang xem và bỏ bản ghi chưa đủ điểm
            if (otherSemester.getDateStart().isAfter(semester.getDateStart()) || Objects.isNull(thang4)) continue;
            BigDecimal oldMax = maxThang4.get(subject.getId());
            if (Objects.isNull(oldMax) || thang4.compareTo(oldMax) > 0) maxThang4.put(subject.getId(), thang4);
            if (ScoreUtil.isDat(tongKet)) monDat.add(subject.getId());
        }

        BigDecimal tongDiemTichLuy = BigDecimal.ZERO;
        int tinChiGpaTichLuy = 0;
        int tinChiTichLuy = 0;
        for (String subjectID: maxThang4.keySet()){
            int soTinChi = subjectRepository.findByID(subjectID).getSoTinChi();
            tongDiemTichLuy = tongDiemTichLuy.add(maxThang4.get(subjectID).multiply(new BigDecimal(soTinChi)));
            tinChiGpaTichLuy += soTinChi;
            //Tín chỉ tích lũy chỉ cộng môn đã đạt, mỗi môn một lần
            if (monDat.contains(subjectID)) tinChiTichLuy += soTinChi;
        }

        TranscriptDTO transcriptDTO = new TranscriptDTO();
        transcriptDTO.setStudentID(student.getId());
        transcriptDTO.setStudentName(student.getFullName());
        transcriptDTO.setSemesterName(semester.getName());
        transcriptDTO.setRows(rows);
        transcriptDTO.setTongTinChiDangKy(tongTinChiDangKy);
        transcriptDTO.setGpaHocKy(ScoreUtil.gpa(tongDiemHocKy, tinChiGpaHocKy));
        transcriptDTO.setGpaTichLuy(ScoreUtil.gpa(tongDiemTichLuy, tinChiGpaTichLuy));
        transcriptDTO.setTinChiTichLuy(tinChiTichLuy);
        return transcriptDTO;
    }

    @Override
    public int checkUpdateScore(String lopHocPhanID, CurrentUser currentUser) {
        LopHocPhan lopHocPhan = lopHocPhanRepository.findByID(lopHocPhanID);
        if (Objects.isNull(lopHocPhan)) return 1;
        Semester semester = semesterRepository.findByID(lopHocPhan.getSemesterID());
        if (Objects.isNull(semester)) return 1;
        return checkScorePermission(lopHocPhan, semester, currentUser);
    }

    @Override
    public ClassStatisticDTO findStatistic(String lopHocPhanID, CurrentUser currentUser) {
        List<RegisterCourseDTO> registerCourseDTOS = findByLopHocPhanID(lopHocPhanID, currentUser);
        if (Objects.isNull(registerCourseDTOS)) return null;

        int soDuDiem = 0;
        int soRot = 0;
        BigDecimal tong = BigDecimal.ZERO;
        BigDecimal caoNhat = null;
        BigDecimal thapNhat = null;
        //Chỉ tính sinh viên đã đủ 3 cột điểm
        for (RegisterCourseDTO registerCourseDTO : registerCourseDTOS) {
            BigDecimal tongKet = registerCourseDTO.getTongKet();
            if (Objects.isNull(tongKet)) continue;
            soDuDiem++;
            tong = tong.add(tongKet);
            if (Objects.isNull(caoNhat) || tongKet.compareTo(caoNhat) > 0) caoNhat = tongKet;
            if (Objects.isNull(thapNhat) || tongKet.compareTo(thapNhat) < 0) thapNhat = tongKet;
            if (!ScoreUtil.isDat(tongKet)) soRot++;
        }

        ClassStatisticDTO classStatisticDTO = new ClassStatisticDTO();
        classStatisticDTO.setLopHocPhanID(lopHocPhanID);
        classStatisticDTO.setSoSinhVien(registerCourseDTOS.size());
        classStatisticDTO.setSoDuDiem(soDuDiem);
        if (soDuDiem > 0)
            classStatisticDTO.setTrungBinh(tong.divide(new BigDecimal(soDuDiem), 2, RoundingMode.HALF_UP));
        classStatisticDTO.setCaoNhat(caoNhat);
        classStatisticDTO.setThapNhat(thapNhat);
        classStatisticDTO.setSoRot(soRot);
        return classStatisticDTO;
    }

    //Trả 2 nếu giảng viên không dạy lớp, 3 nếu học kỳ không cho nhập điểm, 6 nếu được nhập
    private int checkScorePermission(LopHocPhan lopHocPhan, Semester semester, CurrentUser currentUser) {
        if (Role.GIANG_VIEN.equals(currentUser.getRole())){
            //Giảng viên chỉ nhập điểm lớp mình dạy, khi học kỳ DANG_HOC
            if (!currentUser.getUserName().equals(lopHocPhan.getLecturerID())) return 2;
            if (!SemesterStatus.DANG_HOC.equals(semester.getStatus())) return 3;
        }else{
            //Admin nhập thay khi học kỳ DANG_HOC hoặc DA_KET_THUC
            if (!SemesterStatus.DANG_HOC.equals(semester.getStatus())
                    && !SemesterStatus.DA_KET_THUC.equals(semester.getStatus())) return 3;
        }
        return 6;
    }

    //Điểm null là chưa nhập, hợp lệ; có điểm thì phải từ 0 đến 10
    private boolean isValidScore(BigDecimal score) {
        if (Objects.isNull(score)) return true;
        return score.compareTo(BigDecimal.ZERO) >= 0 && score.compareTo(BigDecimal.TEN) <= 0;
    }

    //Gom điểm thành phần, tổng kết, thang 4 và kết quả để hiển thị
    private RegisterCourseDTO toScoreDTO(RegisterCourse registerCourse, Subject subject, Semester semester) {
        RegisterCourseDTO registerCourseDTO = new RegisterCourseDTO(
                registerCourse.getStudentID(),
                registerCourse.getLopHocPhanID(),
                subject.getName(),
                subject.getSoTinChi(),
                semester.getName(),
                registerCourse.getDiemChuyenCan(),
                registerCourse.getDiemGiuaKy(),
                registerCourse.getDiemCuoiKy()
        );
        BigDecimal tongKet = ScoreUtil.tongKet(registerCourse);
        registerCourseDTO.setSubjectID(subject.getId());
        registerCourseDTO.setTongKet(tongKet);
        registerCourseDTO.setThang4(ScoreUtil.thang4(tongKet));
        registerCourseDTO.setKetQua(ScoreUtil.ketQua(tongKet));
        return registerCourseDTO;
    }
}
