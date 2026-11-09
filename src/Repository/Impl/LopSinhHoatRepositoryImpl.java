package Repository.Impl;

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
    public LinkedHashMap<String, LopSinhHoat> findAll() {
        return this.lopSinhHoats;
    }

    @Override
    public LopSinhHoat findLopSinhHoatByID(String id) {
        return lopSinhHoats.get(id);
    }

    @Override
    public void save(LopSinhHoat lopSinhHoat) {
        boolean isUpdate = false;

        if(this.lopSinhHoats.containsKey(lopSinhHoat.getId())){
            lopSinhHoats.replace(lopSinhHoat.getId(), lopSinhHoat);
            isUpdate = true;
        }

        if (!isUpdate){
            lopSinhHoats.put(lopSinhHoat.getId() ,lopSinhHoat);
        }
        writeAll(lopSinhHoats);
    }

    @Override
    public boolean deleteLopSinhHoat(String lopSinhHoatID) {
        lopSinhHoats.remove(lopSinhHoatID);
        writeAll(lopSinhHoats);
        return true;
    }

    @Override
    public LopSinhHoat findLopSinhHoatByName(String lopSinhHoatName) {
        for (LopSinhHoat lopSinhHoat: lopSinhHoats.values()){
            if (lopSinhHoatName.equalsIgnoreCase(lopSinhHoat.getName())){
                return lopSinhHoat;
            }
        }
        return null;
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
