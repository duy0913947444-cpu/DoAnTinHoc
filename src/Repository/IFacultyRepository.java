package Repository;

import Entity.Faculty;

import java.util.ArrayList;

public interface IFacultyRepository {
    ArrayList<Faculty> findAll();

    void save(Faculty faculty);

    boolean deleteFaculty(Faculty faculty);
}
