package Service;

import DTO.FacultyDTO;
import DTO.SemesterDTO;
import Request.SemesterRequest;

import java.util.ArrayList;

public interface ISemsterService {
    ArrayList<SemesterDTO> findAll();

    ArrayList<SemesterDTO> findByName(String subString);

    boolean createFaculty(ArrayList<SemesterRequest> semesterRequests);

    boolean deleteFaculty(SemesterRequest semesterRequest);
}
