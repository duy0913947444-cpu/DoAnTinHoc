package Controller;

import DTO.ClassStatisticDTO;
import DTO.CurrentUser;
import DTO.RegisterCourseDTO;
import DTO.TranscriptDTO;
import Enums.Role;
import Service.IRegisterCourseService;

import java.math.BigDecimal;
import java.util.List;

public class RegisterCourseController {
    private final IRegisterCourseService registerCourseService;

    public RegisterCourseController(IRegisterCourseService registerCourseService) {
        this.registerCourseService = registerCourseService;
    }

    //Admin làm thay mọi sinh viên; sinh viên chỉ thao tác trên mã của chính mình
    private boolean canAccess(String studentID, CurrentUser currentUser) {
        if (Role.ADMIN.equals(currentUser.getRole())) return true;
        return Role.SINH_VIEN.equals(currentUser.getRole()) && currentUser.getUserName().equals(studentID);
    }

    public int register(String studentID, String lopHocPhanID, CurrentUser currentUser) {
        if (!canAccess(studentID, currentUser)) return 0;
        return registerCourseService.register(studentID, lopHocPhanID);
    }

    public int cancel(String studentID, String lopHocPhanID, CurrentUser currentUser) {
        if (!canAccess(studentID, currentUser)) return 0;
        return registerCourseService.cancel(studentID, lopHocPhanID);
    }

    public List<RegisterCourseDTO> findByStudentAndSemesterName(String studentID, String semesterName,
                                                                CurrentUser currentUser) {
        if (!canAccess(studentID, currentUser)) return null;
        return registerCourseService.findByStudentAndSemesterName(studentID, semesterName);
    }

    //Admin xem mọi lớp, giảng viên chỉ lớp mình dạy (kiểm tra ở Service)
    public List<RegisterCourseDTO> findByLopHocPhanID(String lopHocPhanID, CurrentUser currentUser) {
        if (!Role.ADMIN.equals(currentUser.getRole()) && !Role.GIANG_VIEN.equals(currentUser.getRole())) return null;
        return registerCourseService.findByLopHocPhanID(lopHocPhanID, currentUser);
    }

    public int updateScore(String studentID, String lopHocPhanID, BigDecimal diemChuyenCan, BigDecimal diemGiuaKy,
                           BigDecimal diemCuoiKy, CurrentUser currentUser) {
        if (!Role.ADMIN.equals(currentUser.getRole()) && !Role.GIANG_VIEN.equals(currentUser.getRole())) return 0;
        return registerCourseService.updateScore(studentID, lopHocPhanID, diemChuyenCan, diemGiuaKy, diemCuoiKy,
                currentUser);
    }

    public TranscriptDTO findTranscript(String studentID, String semesterName, CurrentUser currentUser) {
        if (!canAccess(studentID, currentUser) &&
            !Role.GIANG_VIEN.equals(currentUser.getRole())) return null;
        return registerCourseService.findTranscript(studentID, semesterName);
    }

    //Kiểm tra quyền nhập điểm của lớp trước khi hỏi từng sinh viên
    public int checkUpdateScore(String lopHocPhanID, CurrentUser currentUser) {
        if (!Role.ADMIN.equals(currentUser.getRole()) && !Role.GIANG_VIEN.equals(currentUser.getRole())) return 0;
        return registerCourseService.checkUpdateScore(lopHocPhanID, currentUser);
    }

    public ClassStatisticDTO findStatistic(String lopHocPhanID, CurrentUser currentUser) {
        if (!Role.ADMIN.equals(currentUser.getRole()) && !Role.GIANG_VIEN.equals(currentUser.getRole())) return null;
        return registerCourseService.findStatistic(lopHocPhanID, currentUser);
    }
}
