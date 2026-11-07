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
    public boolean deleteFaculty(Faculty faculty) {
//        for (int i = 0; i < this.faculties.size(); i++){
//            if(faculty.getName().equalsIgnoreCase(this.faculties.get(i).getName())){
//                this.faculties.remove(i);
//                writeAll(this.faculties);
//                return true;
//            }
//        }
        return false;
    }
}
