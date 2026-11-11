package Service;

import DTO.SubjectDTO;

import java.util.List;

public interface ISubjectService {
    List<SubjectDTO> findAll();

    boolean createSubject(SubjectDTO subjectDTO);

    SubjectDTO findByID(String subjectID);

    boolean updateSubject(SubjectDTO subjectDTO);

    int deleteSubject(String subjectID);
}
