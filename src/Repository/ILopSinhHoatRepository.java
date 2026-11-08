package Repository;

import Entity.LopSinhHoat;

import java.util.ArrayList;

public interface ILopSinhHoatRepository {
    ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID);
}
