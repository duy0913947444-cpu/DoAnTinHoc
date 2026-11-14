package Service;

import DTO.LecturerDTO;

import java.util.ArrayList;
import java.util.List;

public interface ILecturerService {
    ArrayList<LecturerDTO> findAll();

    boolean createLecturer(LecturerDTO lecturerDTO);

    LecturerDTO findByID(String lecturerID);

    boolean updateLecturer(LecturerDTO lecturerDTO);

    int deleteByID(String lecturerID);

    List<LecturerDTO> findLecturerByName(String lecturerName);
}
