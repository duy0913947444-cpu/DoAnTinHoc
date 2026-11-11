package Service;

import DTO.LecturerDTO;

import java.util.ArrayList;

public interface ILecturerService {
    ArrayList<LecturerDTO> findAll();

    boolean createLecturer(LecturerDTO lecturerDTO);

    LecturerDTO findByID(String lecturerID);

    boolean updateLecturer(LecturerDTO lecturerDTO);

    int deleteByID(String lecturerID);
}
