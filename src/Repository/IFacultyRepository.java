package Repository;

import Entity.Faculty;

import java.util.LinkedHashMap;

public interface IFacultyRepository {
    LinkedHashMap<String, Faculty> findAll();

    void save(Faculty faculty);

    boolean deleteFaculty(String falcutyID);

    Faculty findByID(String id);

    Faculty findByName(String facultyName);
}
