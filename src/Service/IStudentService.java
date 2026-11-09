package Service;

import DTO.StudentDTO;

import java.util.ArrayList;

public interface IStudentService {
    ArrayList<StudentDTO> findAll();

    boolean createStudent(StudentDTO studentDTO);
}
