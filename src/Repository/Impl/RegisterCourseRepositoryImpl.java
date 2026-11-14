package Repository.Impl;

import Entity.RegisterCourse;
import Repository.IRegisterCourseRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class RegisterCourseRepositoryImpl extends CsvTemplate<RegisterCourse> implements IRegisterCourseRepository {
    private LinkedHashMap<String, RegisterCourse> registerCourses  = readAll();

    public RegisterCourseRepositoryImpl() {
        super(new Path().getRegisterCoursePath(), new Header().getRegisterCourseHeader());
    }

    //Khóa kép (ma_sv, ma_lhp)
    @Override
    protected String keyOf(String[] cols) {
        return cols[0] + "_" + cols[1];
    }

    @Override
    protected RegisterCourse toObject(String[] cols) {
        return new RegisterCourse(
                cols[0],
                cols[1],
                toScore(cols[2]),
                toScore(cols[3]),
                toScore(cols[4])
        );
    }

    @Override
    protected String[] toCols(RegisterCourse entity) {
        String[] cols = new String[5];
        cols[0] = entity.getStudentID();
        cols[1] = entity.getLopHocPhanID();
        cols[2] = toCell(entity.getDiemChuyenCan());
        cols[3] = toCell(entity.getDiemGiuaKy());
        cols[4] = toCell(entity.getDiemCuoiKy());
        return cols;
    }

    //Ô trống trong file là chưa nhập điểm
    private BigDecimal toScore(String cell) {
        if (cell.isBlank()) return null;
        return new BigDecimal(cell);
    }

    private String toCell(BigDecimal score) {
        if (Objects.isNull(score)) return "";
        return score.toPlainString();
    }

    @Override
    public List<RegisterCourse> findByLopHocPhanID(String lopHocPhanID) {
        List<RegisterCourse> result = new ArrayList<>();
        for (RegisterCourse registerCourse : registerCourses.values()) {
            if (lopHocPhanID.equals(registerCourse.getLopHocPhanID())) {
                result.add(registerCourse);
            }
        }
        return result;
    }

    @Override
    public List<RegisterCourse> findByStudentID(String studentID) {
        List<RegisterCourse> result = new ArrayList<>();
        for (RegisterCourse registerCourse : registerCourses.values()) {
            if (studentID.equals(registerCourse.getStudentID())) {
                result.add(registerCourse);
            }
        }
        return result;
    }

    @Override
    public RegisterCourse findByID(String studentID, String lopHocPhanID) {
        return registerCourses.get(studentID + "_" + lopHocPhanID);
    }

    @Override
    public void save(RegisterCourse registerCourse) {
        boolean isUpdate = false;

        if(this.registerCourses.containsKey(registerCourse.getKey())){
            registerCourses.replace(registerCourse.getKey(), registerCourse);
            isUpdate = true;
        }

        if (!isUpdate){
            registerCourses.put(registerCourse.getKey(), registerCourse);
        }
        writeAll(registerCourses);
    }

    @Override
    public boolean deleteRegisterCourse(String studentID, String lopHocPhanID) {
        registerCourses.remove(studentID + "_" + lopHocPhanID);
        writeAll(registerCourses);
        return true;
    }
}
