package Service;

import Entity.Faculty;

import java.util.ArrayList;

public interface IFacultyService {
    ArrayList<Faculty> findAll();

    ArrayList<Faculty> findByName(String subString);

    Integer createFaculty(ArrayList<Faculty> facultyRequests);
}
