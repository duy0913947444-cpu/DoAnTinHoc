package Repository.Impl;

import Entity.RegisterCourse;
import Repository.IRegisterCourseRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.LinkedHashMap;

public class RegisterCourseRepositoryImpl extends CsvTemplate<RegisterCourse> implements IRegisterCourseRepository {
    private LinkedHashMap<String, RegisterCourse> registerCourses  = readAll();

    public RegisterCourseRepositoryImpl() {
        super(new Path().getRegisterCoursePath(), new Header().getRegisterCourseHeader());
    }

    @Override
    protected RegisterCourse toObject(String[] cols) {
        return new RegisterCourse(
                cols[0],
                cols[1],
                Float.parseFloat(cols[2]),
                Float.parseFloat(cols[3]),
                Float.parseFloat(cols[4])

        );
    }

    @Override
    protected String[] toCols(RegisterCourse entity) {
        String[] cols = new String[5];
        cols[0] = entity.getStudentID();
        cols[1] = entity.getLopHocPhanID();
        cols[2] = String.valueOf(entity.getDiemChuyenCan());
        cols[3] = String.valueOf(entity.getDiemGiuaKy());
        cols[4] = String.valueOf(entity.getDiemCuoiKy());
        return cols;
    }
    @Override
    public java.util.List<RegisterCourse> findByLopHocPhanID(String lopHocPhanID) {
        java.util.List<RegisterCourse> result = new java.util.ArrayList<>();
        for (RegisterCourse registerCourse : registerCourses.values()) {
            if (lopHocPhanID.equals(registerCourse.getLopHocPhanID())) {
                result.add(registerCourse);
            }
        }
        return result;
    }
}
