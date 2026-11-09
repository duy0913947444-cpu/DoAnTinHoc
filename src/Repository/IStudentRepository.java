package Repository;

import Entity.Student;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public interface IStudentRepository {
    LinkedHashMap<String, Student> findAll();

    void save(Student student);

    ArrayList<Student> findByLopSinhHoatID(String lopSinhHoatID);

    Student  findByID(String id);
}
