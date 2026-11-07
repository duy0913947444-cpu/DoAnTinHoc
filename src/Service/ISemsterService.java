package Service;

import Entity.Semester;

import java.util.ArrayList;

public interface ISemsterService {
    ArrayList<Semester> findAll();

    ArrayList<Semester> findByName(String subString);

    int createSemester(ArrayList<Semester> semesterRequests);
}
