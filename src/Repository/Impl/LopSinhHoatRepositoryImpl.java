package Repository.Impl;

import Controller.LopSinhHoatController;
import Entity.LopSinhHoat;
import Repository.ILopSinhHoatRepository;
import Utils.CsvTemplate;
import Utils.Header;
import Utils.Path;

import java.util.ArrayList;
import java.util.LinkedHashMap;

public class LopSinhHoatRepositoryImpl extends CsvTemplate<LopSinhHoat> implements ILopSinhHoatRepository {

    private LinkedHashMap<String, LopSinhHoat> lopSinhHoats = readAll();

    public LopSinhHoatRepositoryImpl() {
        super(new Path().getLopSinhHoatPath(), new Header().getLopSinhHoatHeader());
    }

    @Override
    public ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID) {
        ArrayList<LopSinhHoat> results = new ArrayList<>();
        for (LopSinhHoat lopSinhHoat: lopSinhHoats.values()){
            if(falcutyID.equals(lopSinhHoat.getFacultyID())){
                results.add(lopSinhHoat);
            }
        }
        return results;
    }

    @Override
    protected LopSinhHoat toObject(String[] cols) {
        return new LopSinhHoat(cols[0], cols[1], cols[2]);
    }

    @Override
    protected String[] toCols(LopSinhHoat entity) {
        String[] cols = new String[3];
        cols[0] = entity.getId();
        cols[1] = entity.getName();
        cols[2] = entity.getFacultyID();
        return cols;
    }
}
