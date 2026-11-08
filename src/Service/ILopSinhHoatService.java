package Service;

import Entity.LopSinhHoat;

import java.util.ArrayList;

public interface ILopSinhHoatService {
    ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID);
}
