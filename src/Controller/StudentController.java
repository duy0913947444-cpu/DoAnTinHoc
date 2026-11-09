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
}
