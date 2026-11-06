package Repository.Impl;

import Entity.Semester;
import Enums.SemesterStatus;
import Repository.ISemesterRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Objects;

public class SemesterRepositoryImpl extends CsvTemplate<Semester> implements ISemesterRepository {

    private ArrayList<Semester> semesters = readAll();

    protected SemesterRepositoryImpl(String path, String header) {
        super(new Path().getSemesterPath(), new Header().getSemesterHeader());
    }

    @Override
    protected Semester toObject(String[] cols) {
        //ma_hoc_ky,ten_hoc_ky,ngay_bat_dau,ngay_ket_thuc,trang_thai
        Semester semester = new Semester();
        semester.setId(Integer.parseInt(cols[0]));
        semester.setName(cols[1]);
        semester.setDateStart(LocalDate.parse(cols[2]));
        semester.setDateFinish(LocalDate.parse(cols[3]));
        semester.setStatus(SemesterStatus.valueOf(cols[4]));
        return semester;
    }

    @Override
    protected String[] toCols(Semester entity) {
        String[] cols = new String[5];
        cols[0] = String.valueOf(entity.getId());
        cols[1] = String.valueOf(entity.getName());
        cols[2] = String.valueOf(entity.getDateStart());
        cols[3] = String.valueOf(entity.getDateFinish());
        cols[4] = String.valueOf(entity.getStatus());
        return cols;
    }



    @Override
    public ArrayList<Semester> findAll() {
        return this.semesters;
    }

    @Override
    public void save(Semester semester) {
        boolean isUpdate = false;

        for (int i = 0; i < this.semesters.size(); i++){
            if (semesters.get(i).getId().equals(semester.getId())){
                semesters.set(i, semester);
                isUpdate = true;
                break;
            }
        }
        if (!isUpdate){
            semesters.add(semester);
        }
        writeAll(semesters);
    }

    @Override
    public boolean deleteById(Integer id) {
        if (Objects.nonNull(semesters.get(id))){
            this.semesters.remove(id);
            writeAll(this.semesters);
            return true;
        }
        return false;
    }

    @Override
    public boolean deleteByName(String name) {
        for (int i = 0; i < this.semesters.size(); i++){
            if(name.equalsIgnoreCase(this.semesters.get(i).getName())){
                this.semesters.remove(i);
                writeAll(this.semesters);
                return true;
            }
        }
        return false;
    }
}
