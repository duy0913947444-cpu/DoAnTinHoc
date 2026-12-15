package Repository;

import Entity.Semester;
import Enums.SemesterStatus;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface ISemesterRepository {
    LinkedHashMap<String, Semester> findAll();

    void save(Semester semester);

    Semester findByID(String id);

    Semester findByName(String name);

    ArrayList<Semester> findByStatus(Semester semester);
}
