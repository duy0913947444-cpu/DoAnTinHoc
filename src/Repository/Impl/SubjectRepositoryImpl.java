package Repository.Impl;

import Entity.Subject;
import Repository.ISubjectRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class SubjectRepositoryImpl extends CsvTemplate<Subject> implements ISubjectRepository {
    private LinkedHashMap<String, Subject> subjects = readAll();

    public SubjectRepositoryImpl() {
        super(new Path().getSubjectPath(), new Header().getSubjectHeader());
    }

    @Override
    protected Subject toObject(String[] cols) {
        return new Subject(cols[0], cols[1], Integer.parseInt(cols[2]),
                cols[3], Integer.parseInt(cols[4]));
    }

    @Override
    protected String[] toCols(Subject entity) {
        String[] cols = new String[5];
        cols[0] = entity.getId();
        cols[1] = entity.getName();
        cols[2] = entity.getSoTinChi().toString();
        cols[3] = entity.getFacultyID();
        cols[4] = entity.getDungChung().toString();
        return cols;
    }

    @Override
    public List<Subject> findAll() {
        return subjects.values().stream().toList();
    }

    @Override
    public Subject findByID(String id) {
        return subjects.get(id);
    }

    @Override
    public Subject findByName(String name) {
        for (Subject subject: subjects.values()){
            if (subject.getName().equalsIgnoreCase(name)){
                return subject;
            }
        }
        return null;
    }

    @Override
    public void save(Subject subject) {
        boolean isUpdate = false;

        if(this.subjects.containsKey(subject.getId())){
            subjects.replace(subject.getId(), subject);
            isUpdate = true;
        }

        if (!isUpdate){
            subjects.put(subject.getId() ,subject);
        }
        writeAll(subjects);
    }

    @Override
    public boolean deleteSubject(String subjectID) {
        subjects.remove(subjectID);
        writeAll(subjects);
        return true;
    }

    @Override
    public List<Subject> findByFaculty(String falcutyID) {
        List<Subject> result = new ArrayList<>();
        for (Subject subject: subjects.values()){
            if (subject.getFacultyID().equals(falcutyID)){
                result.add(subject);
            }
        }
        return result;
    }
}
