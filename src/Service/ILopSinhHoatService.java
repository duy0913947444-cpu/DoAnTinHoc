package Service;

import DTO.LopSinhHoatDTO;
import Entity.LopSinhHoat;

import java.util.ArrayList;

public interface ILopSinhHoatService {
    ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID);

    ArrayList<LopSinhHoatDTO> findAll();

    boolean createLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO);

    boolean updateLopSinhHoat(LopSinhHoatDTO lopSinhHoatDTO);

    int deleteLopSinhHoat(String lopSinhHoatID);

    LopSinhHoatDTO findByLopSinhHoatID(String lopSinhHoatID);
}
