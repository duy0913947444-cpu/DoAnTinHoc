package UI.Menu;

import Controller.*;
import DTO.CurrentUser;
import Enums.Role;
import UI.InputHelper;

import java.util.Objects;

public class LoginMenu {
    private final AccountController accountController;
    private final FacultyController facultyController;
    private final LopSinhHoatController lopSinhHoatController;
    private final StudentController studentController;
    private final LecturerController lecturerController;
    private final SubjectController subjectController;
    private final SemesterController semesterController;
    private final LopHocPhanController lopHocPhanController;
    private final RegisterCourseController registerCourseController;



    public LoginMenu(AccountController accountController, FacultyController facultyController, LopSinhHoatController lopSinhHoatController,
                     StudentController studentController, LecturerController lecturerController, SubjectController subjectController,
                     SemesterController semesterController, LopHocPhanController lopHocPhanController, RegisterCourseController registerCourseController) {
        this.accountController = accountController;
        this.facultyController = facultyController;
        this.lopSinhHoatController = lopSinhHoatController;
        this.studentController = studentController;
        this.lecturerController = lecturerController;
        this.subjectController = subjectController;
        this.semesterController = semesterController;
        this.registerCourseController = registerCourseController;
        this.lopHocPhanController = lopHocPhanController;
    }

    private CurrentUser login(){
        String userName = InputHelper.readRequired("User name: ");
        String passWd = InputHelper.readRequired("Password: ");
        return accountController.login(userName, passWd);
    }

    public void manageMenu() {
        while (true) {
            System.out.println("===== HỆ THỐNG QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Đăng nhập");
            System.out.println("0. Thoát");
            if (InputHelper.readMenuChoice(0, 1) == 0) {
                return;
            }

            CurrentUser currentUser = login();
            if (Objects.isNull(currentUser)) {
                System.out.println("Sai tên đăng nhập, mật khẩu hoặc tài khoản đã bị khóa.");
                continue;
            }
            openMenu(currentUser);
        }
    }

    private void openMenu(CurrentUser currentUser){
        switch (currentUser.getRole()){
            case Role.ADMIN:
                AdminMenu adminMenu = new AdminMenu(currentUser, accountController, facultyController
                        ,lopSinhHoatController, studentController, lecturerController,
                        subjectController, semesterController, lopHocPhanController, registerCourseController);
                adminMenu.menu();
                break;
            case Role.GIANG_VIEN:
                LecturerMenu lecturerMenu = new LecturerMenu(currentUser, accountController,
                        lopHocPhanController, registerCourseController);
                lecturerMenu.menu();
                break;
            case Role.SINH_VIEN:
                StudentMenu studentMenu= new StudentMenu(currentUser, accountController,
                        lopHocPhanController, registerCourseController);
                studentMenu.menu();
                break;
        }
    }
}
