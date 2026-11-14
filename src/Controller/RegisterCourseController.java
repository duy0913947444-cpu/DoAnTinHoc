package Controller;

import DTO.CurrentUser;
import DTO.RegisterCourseDTO;
import Enums.Role;
import Service.IRegisterCourseService;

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
}
