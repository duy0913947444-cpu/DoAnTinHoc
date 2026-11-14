package Repository;

import Entity.RegisterCourse;

import java.util.List;

public interface IRegisterCourseRepository {
    List<RegisterCourse> findByLopHocPhanID(String lopHocPhanID);

    List<RegisterCourse> findByStudentID(String studentID);

    RegisterCourse findByID(String studentID, String lopHocPhanID);

    void save(RegisterCourse registerCourse);

    boolean deleteRegisterCourse(String studentID, String lopHocPhanID);
}
