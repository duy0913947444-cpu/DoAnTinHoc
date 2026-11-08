package Service.Impl;

import Entity.LopSinhHoat;
import Repository.ILopSinhHoatRepository;
import Service.ILopSinhHoatService;
import Utils.Validate;

import java.util.ArrayList;

public class LopSinhHoatServiceImpl implements ILopSinhHoatService {
    private final ILopSinhHoatRepository lopSinhHoatRepository;

    public LopSinhHoatServiceImpl(ILopSinhHoatRepository lopSinhHoatRepository) {
        this.lopSinhHoatRepository = lopSinhHoatRepository;
    }

    @Override
    public ArrayList<LopSinhHoat> findByFalcutyID(String falcutyID) {
        if (Validate.isNullOrEmpty(falcutyID) || Validate.hasComma(falcutyID)) return null;
        return lopSinhHoatRepository.findByFalcutyID(falcutyID);
    }
}
