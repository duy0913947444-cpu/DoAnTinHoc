package Service;

import DTO.LopHocPhanDTO;
import Entity.LopHocPhan;

import java.util.List;

public interface ILopHocPhanService {
    List<LopHocPhanDTO> findAll();

    boolean createLopHocPhan(LopHocPhanDTO lopHocPhanDTO);

    LopHocPhanDTO findByID(String lopHocPhanID);

    boolean updateLopHocPhan(LopHocPhanDTO lopHocPhanDTO);

    int deleteLopHocPhan(String lopHocPhanID);
}
