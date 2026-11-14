package Service;

import Entity.Semester;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface ISemsterService {
    ArrayList<Semester> findAll();

    ArrayList<Semester> findByName(String subString);

    boolean createSemester(Semester semester);

    Semester findByID(String semesterID);

    boolean updateSemester(Semester semester);

    int changeStatus(String semesterID);

    LinkedHashMap<String, Integer> findLopHocPhanMissingScore(String semesterID);
}
