package Repository;

import Entity.Semester;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface ISemesterRepository {
    LinkedHashMap<String, Semester> findAll();

    void save(Semester semester);

    boolean deleteById(Integer id);

    boolean deleteByName(String name);
}
