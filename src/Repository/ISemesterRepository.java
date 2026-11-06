package Repository;

import Entity.Semester;

import java.util.ArrayList;

public interface ISemesterRepository {
    ArrayList<Semester> findAll();

    void save(Semester semester);

    boolean deleteById(Integer id);

    boolean deleteByName(String name);
}
