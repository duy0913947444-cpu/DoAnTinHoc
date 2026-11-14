package Service;

import DTO.RegisterCourseDTO;

import java.util.List;

public interface IRegisterCourseService {
    int register(String studentID, String lopHocPhanID);

    int cancel(String studentID, String lopHocPhanID);

    List<RegisterCourseDTO> findByStudentAndSemesterName(String studentID, String semesterName);
}
