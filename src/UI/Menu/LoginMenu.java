package UI.Menu;

import Controller.AccountController;
import DTO.CurrentUser;
import Enums.Role;
import UI.InputHelper;

import java.util.Objects;

public class LoginMenu {
    private final AccountController accountController;

    public LoginMenu(AccountController accountController) {
        this.accountController = accountController;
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
                AdminMenu adminMenu = new AdminMenu(currentUser, accountController);
                adminMenu.menu();
                break;
            case Role.GIANG_VIEN:
                LecturerMenu lecturerMenu = new LecturerMenu(currentUser, accountController);
                lecturerMenu.menu();
                break;
            case Role.SINH_VIEN:
                StudentMenu studentMenu= new StudentMenu(currentUser, accountController);
                studentMenu.menu();
                break;
        }
    }
}
