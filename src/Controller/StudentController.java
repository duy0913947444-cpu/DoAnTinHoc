package Controller;

import DTO.StudentDTO;
import Enums.Role;
import Service.IStudentService;

import java.util.ArrayList;

public class StudentController {
    private final IStudentService studentService;

    public StudentController(IStudentService studentService) {
        this.studentService = studentService;
    }

    public ArrayList<StudentDTO> findAll(Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return studentService.findAll();
    }

    public boolean createStudent(StudentDTO studentDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return studentService.createStudent(studentDTO);
    }

    public StudentDTO findByID(String studentID, Role role) {
        if (!Role.ADMIN.equals(role)) return null;

        return studentService.findByID(studentID);
    }

    public boolean updateStudent(StudentDTO studentDTO, Role role) {
        if (!Role.ADMIN.equals(role)) return false;
        return studentService.updateStudent(studentDTO);
    }

    public int deleteStudent(String studentID, Role role) {
        if (!Role.ADMIN.equals(role)) return 0;
        return studentService.deleteByID(studentID);
    }


    public int countRegistrationsToDelete(String studentID, Role role) {
        if (!Role.ADMIN.equals(role)) return -1;
        return studentService.countRegistrationsToDelete(studentID);
    }

    public ArrayList<StudentDTO> search(String keyword, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return studentService.search(keyword);
    }

    public ArrayList<StudentDTO> findByLopSinhHoatName(String lopSinhHoatName, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return studentService.findByLopSinhHoatName(lopSinhHoatName);
    }

    public ArrayList<StudentDTO> findByFacultyName(String facultyName, Role role) {
        if (!Role.ADMIN.equals(role)) return null;
        return studentService.findByFacultyName(facultyName);
    }
}
