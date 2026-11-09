package Repository.Impl;

import Entity.Student;
import Enums.Gender;
import Enums.PersonStatus;
import Repository.IStudentRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;
import Utils.Validate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class StudentRepositoryImpl extends CsvTemplate<Student> implements IStudentRepository {

    private LinkedHashMap<String, Student> students = readAll();

    public StudentRepositoryImpl() {
        super(new Path().getStudentPath(), new Header().getStudentHeader());
    }

    @Override
    protected Student toObject(String[] cols) {
        Student student = new Student();
        student.setId(cols[0]);
        student.setFullName(cols[1]);
        student.setDOB(LocalDate.parse(cols[2], Validate.DATE_FORMAT));
        student.setGender(Gender.valueOf(cols[3]));
        student.setEmail(cols[4]);
        student.setPhoneNumber(cols[5]);
        student.setLop_sinh_hoat_id(cols[6]);
        student.setPersonStatus(PersonStatus.valueOf(cols[7]));
        return student;
    }

    @Override
    protected String[] toCols(Student entity) {
        String[] cols = new String[8];
        cols[0] = entity.getId();
        cols[1] = entity.getFullName();
        cols[2] = entity.getDOB().format(Validate.DATE_FORMAT);
        cols[3] = entity.getGender().toString();
        cols[4] = entity.getEmail();
        cols[5] = entity.getPhoneNumber();
        cols[6] = entity.getLop_sinh_hoat_id();
        cols[7] = entity.getPersonStatus().toString();
        return cols;
    }

    @Override
    public LinkedHashMap<String, Student> findAll() {
        return readAll();
    }

    @Override
    public void save(Student student) {
        boolean isUpdate = false;

        if(this.students.containsKey(student.getId())){
            students.replace(student.getId(), student);
            isUpdate = true;
        }

        if (!isUpdate){
            students.put(student.getId() ,student);
        }
        writeAll(students);
    }

    @Override
    public ArrayList<Student> findByLopSinhHoatID(String lopSinhHoatID) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student: students.values()){
            if (lopSinhHoatID.equals(student.getLop_sinh_hoat_id())){
                result.add(student);
            }
        }
        return result;
    }

    @Override
    public Student findByID(String id) {
        return students.get(id);
    }
}
