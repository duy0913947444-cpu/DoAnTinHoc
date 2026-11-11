package Service;

import Controller.LopSinhHoatController;
import Entity.Faculty;
import Enums.Role;

import java.util.ArrayList;

public interface IFacultyService {
    ArrayList<Faculty> findAll();

    ArrayList<Faculty> findByName(String subString);

    boolean createFaculty(Faculty facultyRequest);

    boolean updateFaculty(Faculty faculty);

    int deleteFalcuty(String falcutyID);

    Faculty findByID(String facultyID);
}
