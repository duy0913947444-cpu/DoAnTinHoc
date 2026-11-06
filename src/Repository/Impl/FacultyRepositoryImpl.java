package Repository.Impl;

import Entity.Faculty;
import Repository.IFacultyRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.ArrayList;

public class FacultyRepositoryImpl extends CsvTemplate<Faculty> implements IFacultyRepository {
    private ArrayList<Faculty> readAll = readAll();

    public FacultyRepositoryImpl() {
        super(new Path().getFacultyPath(), new Header().getFacultyHeader());
    }

    @Override
    protected Faculty toObject(String[] cols) {
        Faculty faculty = new Faculty();
        faculty.setId(Integer.parseInt(cols[0]));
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
    public ArrayList<Faculty> findAll() {
        return readAll;
    }

    @Override
    public void save(Faculty faculty) {
        readAll.add(faculty);
        writeAll(readAll);
    }

    @Override
    public boolean deleteFaculty(Faculty faculty) {
        for (int i = 0; i < this.readAll.size(); i++){
            if(faculty.getName().equalsIgnoreCase(this.readAll.get(i).getName())){
                this.readAll.remove(i);
                writeAll(this.readAll);
                return true;
            }
        }
        return false;
    }
}
