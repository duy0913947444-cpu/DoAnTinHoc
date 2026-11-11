package Controller;

import DTO.SubjectDTO;
import Enums.Role;
import Service.ISubjectService;

import java.util.List;

public class SubjectController {
    private final ISubjectService subjectService;

    public SubjectController(ISubjectService subjectService) {
        this.subjectService = subjectService;
    }

    public List<SubjectDTO> findAll(Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return subjectService.findAll();
    }

    public boolean createSubject(SubjectDTO subjectDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return subjectService.createSubject(subjectDTO);
    }

    public SubjectDTO findByID(String subjectID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return subjectService.findByID(subjectID);
    }

    public boolean updateSubject(SubjectDTO subjectDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return subjectService.updateSubject(subjectDTO);
    }

    public int deleteSubject(String subjectID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return subjectService.deleteSubject(subjectID);
    }
}
