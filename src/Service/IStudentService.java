package Service;

import DTO.StudentDTO;

import java.util.ArrayList;

public interface IStudentService {
    ArrayList<StudentDTO> findAll();

    boolean createStudent(StudentDTO studentDTO);

    StudentDTO findByID(String studentID);

    boolean updateStudent(StudentDTO studentDTO);

    int deleteByID(String studentID);

    int countRegistrationsToDelete(String studentID);

    ArrayList<StudentDTO> search(String keyword);

    ArrayList<StudentDTO> findByLopSinhHoatName(String lopSinhHoatName);

    ArrayList<StudentDTO> findByFacultyName(String facultyName);
}
