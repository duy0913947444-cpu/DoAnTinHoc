package Controller;

import DTO.LopSinhHoatDTO;
import Entity.LopSinhHoat;
import Enums.Role;
import Service.ILopSinhHoatService;

import java.util.ArrayList;
import java.util.List;

public class LopSinhHoatController {
    private final ILopSinhHoatService lopSinhHoatService;

    public LopSinhHoatController(ILopSinhHoatService lopSinhHoatService) {
        this.lopSinhHoatService = lopSinhHoatService;
    }

    public ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID, Role role) {
        if(!Role.ADMIN.equals(role)) return null;
        return lopSinhHoatService.findByFalcutyID(falcutyID);
    }


    public ArrayList<LopSinhHoatDTO> findAll(Role role) {
        if(!Role.ADMIN.equals(role)) return null;
        return lopSinhHoatService.findAll();
    }

    public boolean createLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO, Role role) {
        if(!Role.ADMIN.equals(role)) return false;
        return lopSinhHoatService.createLopSinhHoat(lopSinhHoatDTO);
    }

    public boolean updateLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO, Role role) {
        if(!Role.ADMIN.equals(role)) return false;
        return lopSinhHoatService.updateLopSinhHoat(lopSinhHoatDTO);
    }

    public int deleteLopSinhHoat(String lopSinhHoatID, Role role) {
        if(!Role.ADMIN.equals(role)) return 0;
        return lopSinhHoatService.deleteLopSinhHoat(lopSinhHoatID);
    }

    public LopSinhHoatDTO findByLopSinHoatByID(Role role, String lopSinhHoatID) {
        if(!Role.ADMIN.equals(role)) return null;
        return lopSinhHoatService.findByLopSinhHoatID(lopSinhHoatID);

    }
}
