package Service;

import DTO.LopHocPhanDTO;
import Entity.LopHocPhan;

import java.util.List;

public interface ILopHocPhanService {
    List<LopHocPhanDTO> findBySemesterName(String semesterName);

    List<LopHocPhanDTO> findOpenForRegistration();

    boolean assignLecturer(String lopHocPhanID, String lecturerID);

    boolean setSoSiToiDa(String lopHocPhanID, int soSiToiDa);

    boolean createLopHocPhan(LopHocPhanDTO lopHocPhanDTO);

    LopHocPhanDTO findByID(String lopHocPhanID);

    int deleteLopHocPhan(String lopHocPhanID);
}
