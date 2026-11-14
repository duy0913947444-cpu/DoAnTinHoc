package Repository.Impl;

import Entity.LopHocPhan;
import Entity.RegisterCourse;
import Repository.ILopHocPhanRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

public class LopHocPhanRepositoryImpl extends CsvTemplate<LopHocPhan> implements ILopHocPhanRepository {

    private LinkedHashMap<String, LopHocPhan> lopHocPhans = readAll();
    public LopHocPhanRepositoryImpl() {
        super(new Path().getLopHocPhanPath(), new Header().getLopHocPhanHeader());
    }

    @Override
    protected LopHocPhan toObject(String[] cols) {
        return new LopHocPhan(
                cols[0],
                cols[1],
                cols[2],
                cols[3],
                Integer.parseInt(cols[4])
        );
    }

    @Override
    protected String[] toCols(LopHocPhan entity) {
        String[] cols = new String[5];
        cols[0] = entity.getId();
        cols[1] = entity.getSubjectID();
        cols[2] = entity.getSemesterID();
        cols[3] = entity.getLecturerID();
        cols[4] = String.valueOf(entity.getSoSiToiDa());
        return cols;
    }

    @Override
    public List<LopHocPhan> findBySemesterID(String id) {
        List<LopHocPhan> result = new ArrayList<>();
        for (LopHocPhan lopHocPhan: lopHocPhans.values()){
            if (lopHocPhan.getSemesterID().equals(id))
                result.add(lopHocPhan);
        }
        return result;
    }

    @Override
    public List<LopHocPhan> findAll() {
        return lopHocPhans.values().stream().toList();
    }

    @Override
    public LopHocPhan findByID(String id) {
        return lopHocPhans.get(id);
    }

    @Override
    public void save(LopHocPhan lopHocPhan) {
        boolean isUpdate = false;

        if(this.lopHocPhans.containsKey(lopHocPhan.getId())){
            lopHocPhans.replace(lopHocPhan.getId(), lopHocPhan);
            isUpdate = true;
        }

        if (!isUpdate){
            lopHocPhans.put(lopHocPhan.getId() ,lopHocPhan);
        }
        writeAll(lopHocPhans);
    }

    @Override
    public boolean deleteLopHocPhan(String id) {
        lopHocPhans.remove(id);
        writeAll(lopHocPhans);
        return true;
    }
}
