package Service;

import Entity.Semester;

import java.util.ArrayList;

public interface ISemsterService {
    ArrayList<Semester> findAll();

    ArrayList<Semester> findByName(String subString);

    boolean createSemester(Semester semester);

    Semester findByID(String semesterID);

    boolean updateSemester(Semester semester);

    int changeStatus(String semesterID);
}
