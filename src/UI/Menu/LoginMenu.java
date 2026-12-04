package UI.Menu;

import Controller.*;
import DTO.AccountDTO;
import DTO.CurrentUser;
import Enums.Role;
import Enums.Status;
import UI.InputHelper;
import Utils.CsvWriteException;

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

        AccountDTO before = accountController.findByName(userName);
        boolean wasLocked = Objects.nonNull(before) && Status.BI_KHOA.equals(before.getStatus());

        CurrentUser currentUser = accountController.login(userName, passWd);
        if (Objects.nonNull(currentUser)) return currentUser;

        //Không tiết lộ sai tên hay sai mật khẩu; chỉ báo riêng khi tài khoản bị khóa
        AccountDTO after = accountController.findByName(userName);
        if (wasLocked) {
            System.out.println("Tài khoản đã bị khóa, liên hệ admin để mở khóa.");
        } else if (Objects.nonNull(after) && Status.BI_KHOA.equals(after.getStatus())) {
            System.out.println("Sai mật khẩu 5 lần liên tiếp, tài khoản đã bị khóa.");
        } else {
            System.out.println("Sai tên đăng nhập hoặc mật khẩu.");
        }
        return null;
    }

    public void manageMenu() {
        while (true) {
            System.out.println("===== HỆ THỐNG QUẢN LÝ SINH VIÊN =====");
            System.out.println("1. Đăng nhập");
            System.out.println("0. Thoát");
            if (InputHelper.readMenuChoice(0, 1) == 0) {
                return;
            }

            CurrentUser currentUser;
            try {
                currentUser = login();
            } catch (CsvWriteException e) {
                System.out.println(e.getMessage());
                continue;
            }
            if (Objects.isNull(currentUser)) continue;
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
