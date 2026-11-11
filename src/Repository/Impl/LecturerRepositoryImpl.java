package Repository.Impl;

import Entity.Lecturer;
import Enums.Gender;
import Enums.PersonStatus;
import Repository.ILecturerRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;
import Utils.Validate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;

public class LecturerRepositoryImpl extends CsvTemplate<Lecturer> implements ILecturerRepository {
    private LinkedHashMap<String, Lecturer> lecturers = readAll();

    public LecturerRepositoryImpl() {
        super(new Path().getLecturerPath(), new Header().getLecturerHeader());
    }

    @Override
    protected Lecturer toObject(String[] cols) {
        return new Lecturer(cols[0], cols[1], LocalDate.parse(cols[2], Validate.DATE_FORMAT),
                Gender.valueOf(cols[3]),cols[4],cols[5],cols[6], PersonStatus.valueOf(cols[7]));
    }

    @Override
    protected String[] toCols(Lecturer entity) {
        String[] cols = new String[8];
        cols[0] = entity.getId();
        cols[1] = entity.getFullName();
        cols[2] = entity.getDOB().format(Validate.DATE_FORMAT);
        cols[3] = entity.getGender().toString();
        cols[4] = entity.getEmail();
        cols[5] = entity.getPhoneNumber();
        cols[6] = entity.getFacultyID();
        cols[7] = entity.getStatus().toString();
        return cols;
    }
    
    @Override
    public LinkedHashMap<String, Lecturer> findAll() {
        return lecturers;
    }

    @Override
    public void save(Lecturer lecturer) {
        boolean isUpdate = false;

        if(this.lecturers.containsKey(lecturer.getId())){
            lecturers.replace(lecturer.getId(), lecturer);
            isUpdate = true;
        }

        if (!isUpdate){
            lecturers.put(lecturer.getId() ,lecturer);
        }
        writeAll(lecturers);
    }

    @Override
    public ArrayList<Lecturer> findByFacultyID(String facultyID) {
        ArrayList<Lecturer> result = new ArrayList<>();
        for (Lecturer lecturer: lecturers.values()){
            if (facultyID.equals(lecturer.getFacultyID())){
                result.add(lecturer);
            }
        }
        return result;
    }

    @Override
    public Lecturer findByID(String id) {
        return lecturers.get(id);
    }
}
