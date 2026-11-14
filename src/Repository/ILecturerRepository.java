package Repository;

import Entity.Lecturer;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface ILecturerRepository {
    LinkedHashMap<String, Lecturer> findAll();

    void save(Lecturer lecturer);

    ArrayList<Lecturer> findByFacultyID(String facultyID);

    Lecturer findByID(String id);

}
