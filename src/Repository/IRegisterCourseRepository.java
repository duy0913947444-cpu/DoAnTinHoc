package Repository;

import Entity.RegisterCourse;

import java.util.List;

public interface IRegisterCourseRepository {
    List<RegisterCourse> findByLopHocPhanID(String lopHocPhanID);

}
