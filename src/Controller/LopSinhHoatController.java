package Controller;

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
}
