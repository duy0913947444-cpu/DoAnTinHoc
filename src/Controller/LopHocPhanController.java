package Controller;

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

    public List<LopHocPhanDTO> findAll(Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lopHocPhanService.findAll();
    }

    public boolean createLopHocPhan(LopHocPhanDTO lopHocPhanDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lopHocPhanService.createLopHocPhan(lopHocPhanDTO);
    }

    public LopHocPhanDTO findByID(String lopHocPhanID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lopHocPhanService.findByID(lopHocPhanID);
    }

    public boolean updateLopHocPhan(LopHocPhanDTO lopHocPhanDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lopHocPhanService.updateLopHocPhan(lopHocPhanDTO);
    }
    public int deleteLopHocPhan(String lopHocPhanID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return lopHocPhanService.deleteLopHocPhan(lopHocPhanID);
    }
}
