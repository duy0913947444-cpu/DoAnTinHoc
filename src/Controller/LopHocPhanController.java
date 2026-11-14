package Controller;

import DTO.CurrentUser;
import DTO.LopHocPhanDTO;
import Entity.LopHocPhan;
import Enums.Role;
import Service.ILopHocPhanService;

import java.awt.geom.AffineTransform;
import java.util.ArrayList;
import java.util.List;

public class LopHocPhanController {
    private final ILopHocPhanService lopHocPhanService;

    public LopHocPhanController(ILopHocPhanService lopHocPhanService) {
        this.lopHocPhanService = lopHocPhanService;
    }

    //Admin và sinh viên đều xem được lớp đang mở đăng ký
    public List<LopHocPhanDTO> findOpenForRegistration(Role role) {
        if (!Role.ADMIN.equals(role) && !Role.SINH_VIEN.equals(role)) return null;
        return lopHocPhanService.findOpenForRegistration();
    }

    public List<LopHocPhanDTO> findBySemesterName(String semesterName, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lopHocPhanService.findBySemesterName(semesterName);
    }

    //Giảng viên chỉ xem lớp mình dạy
    public List<LopHocPhanDTO> findTeachingBySemesterName(String semesterName, CurrentUser currentUser) {
        if (!Role.GIANG_VIEN.equals(currentUser.getRole())) return null;
        return lopHocPhanService.findByLecturerAndSemesterName(currentUser.getUserName(), semesterName);
    }

    public boolean assignLecturer(String lopHocPhanID, String lecturerID, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lopHocPhanService.assignLecturer(lopHocPhanID, lecturerID);
    }

    public boolean setSoSiToiDa(String lopHocPhanID, int soSiToiDa, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lopHocPhanService.setSoSiToiDa(lopHocPhanID, soSiToiDa);
    }

    public boolean createLopHocPhan(LopHocPhanDTO lopHocPhanDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lopHocPhanService.createLopHocPhan(lopHocPhanDTO);
    }

    public LopHocPhanDTO findByID(String lopHocPhanID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lopHocPhanService.findByID(lopHocPhanID);
    }

    public int deleteLopHocPhan(String lopHocPhanID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return lopHocPhanService.deleteLopHocPhan(lopHocPhanID);
    }
}
