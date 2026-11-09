package Repository;

import Entity.LopSinhHoat;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface ILopSinhHoatRepository {
    ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID);

    LinkedHashMap<String, LopSinhHoat> findAll();

    LopSinhHoat findLopSinhHoatByID(String id);

    void save(LopSinhHoat lopSinhHoat);

    boolean deleteLopSinhHoat(String lopSinhHoatID);

    LopSinhHoat findLopSinhHoatByName(String lopSinhHoatName);
}
