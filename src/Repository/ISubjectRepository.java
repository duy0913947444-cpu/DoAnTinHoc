package Repository;

import Entity.Subject;

import java.util.List;

public interface ISubjectRepository {
    List<Subject> findAll();

    Subject findByID(String id);

    Subject findByName(String name);

    void save(Subject subject);

    boolean deleteSubject(String subjectID);

    List<Subject> findByFaculty(String falcutyID);
}
