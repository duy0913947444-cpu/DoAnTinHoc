package Repository.Impl;

import Entity.Faculty;
import Repository.IFacultyRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.LinkedHashMap;

public class FacultyRepositoryImpl extends CsvTemplate<Faculty> implements IFacultyRepository {
    private LinkedHashMap<String, Faculty> faculties = readAll();

    public FacultyRepositoryImpl() {
        super(new Path().getFacultyPath(), new Header().getFacultyHeader());
    }

    @Override
    protected Faculty toObject(String[] cols) {
        Faculty faculty = new Faculty();
        faculty.setId(cols[0]);
        faculty.setName(cols[1]);
        return faculty;
    }

    @Override
    protected String[] toCols(Faculty entity) {
        String[] cols = new String[2];
        cols[0] = String.valueOf(entity.getId());
        cols[1] = entity.getName();
        return cols;
    }

    @Override
    public LinkedHashMap<String, Faculty> findAll() {
        return faculties;
    }

    @Override
    public void save(Faculty faculty) {
        boolean isUpdate = false;

        if(this.faculties.containsKey(faculty.getId())){
            faculties.replace(faculty.getId(), faculty);
            isUpdate = true;
        }

        if (!isUpdate){
            faculties.put(faculty.getId() ,faculty);
        }
        writeAll(faculties);
    }

    @Override
    public boolean deleteFaculty(String facultyID) {
        faculties.remove(facultyID);
        writeAll(faculties);
        return true;
    }

    @Override
    public Faculty findByID(String id) {
        return faculties.get(id);
    }

    @Override
    public Faculty findByName(String facultyName) {
        for (Faculty faculty: faculties.values()){
            if (facultyName.equalsIgnoreCase(faculty.getName()))
                return faculty;
        }
        return null;
    }
}
