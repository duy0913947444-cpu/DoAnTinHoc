package Controller;

import DTO.LecturerDTO;
import Enums.Role;
import Service.ILecturerService;

import java.util.ArrayList;
import java.util.List;

public class LecturerController {
    private final ILecturerService lecturerService;

    public LecturerController(ILecturerService lecturerService) {
        this.lecturerService = lecturerService;
    }

    public ArrayList<LecturerDTO> findAll(Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lecturerService.findAll();
    }

    public boolean createLecturer(LecturerDTO lecturerDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lecturerService.createLecturer(lecturerDTO);
    }

    public LecturerDTO findByID(String lecturerID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;

        return lecturerService.findByID(lecturerID);
    }

    public boolean updateLecturer(LecturerDTO lecturerDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return lecturerService.updateLecturer(lecturerDTO);
    }

    public int deleteLecturer(String lecturerID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return lecturerService.deleteByID(lecturerID);
    }

    public List<LecturerDTO> findLecturerByName(String lecturerName, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return lecturerService.findLecturerByName(lecturerName);
    }
}
