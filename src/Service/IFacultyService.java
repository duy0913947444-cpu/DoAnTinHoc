package Service;

import DTO.FacultyDTO;
import Request.FacultyRequest;

import java.util.ArrayList;

public interface IFacultyService {
    ArrayList<FacultyDTO> findAll();

    ArrayList<FacultyDTO> findByName(String subString);

    void createFaculty(ArrayList<FacultyRequest> facultyRequests);

    boolean deleteFaculty(FacultyRequest facultyRequest);
}
