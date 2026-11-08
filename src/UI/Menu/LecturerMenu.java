package UI.Menu;

import Controller.AccountController;
import DTO.CurrentUser;
import UI.InputHelper;

public class LecturerMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;

    public LecturerMenu(CurrentUser currentUser, AccountController accountController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
    }
    private void printMenu() {
        System.out.println("====== MENU GIẢNG VIÊN ======");
        System.out.println("1. Xem lớp học phần tôi dạy theo học kỳ");
        System.out.println("2. Xem danh sách sinh viên của lớp");
        System.out.println("3. Nhập, sửa điểm");
        System.out.println("4. Thống kê điểm lớp");
        System.out.println("5. Đổi mật khẩu");
        System.out.println("0. Đăng xuất");
    }

    public void menu() {
        while (true) {
            printMenu();
            int choice = InputHelper.readMenuChoice(0, 5);
            switch (choice) {
                case 0:
                    return;
                case 1:
                    // hỏi mã học kỳ, in các lớp mình dạy
                    break;
                case 2:
                    // hỏi mã lớp, in danh sách sinh viên kèm điểm
                    break;
                case 3:
                    // hỏi mã lớp, mã sinh viên, nhập 3 cột điểm
                    break;
                case 4:
                    // hỏi mã lớp, in trung bình, cao nhất, thấp nhất, số rớt
                    break;
                case 5:
                    printChangePassword();
                    changePassword();
                    // đổi mật khẩu

                    break;
            }
        }
    }

    private void changePassword() {
        String oldPass = InputHelper.readRequired("Nhập password cũ: ");
        String newPass = InputHelper.readRequired("Nhập password mới: ");
        if (!newPass.equals(InputHelper.readRequired("Nhập lại: "))){
            System.out.println("new password không khớp");
            return;
        }
        if(accountController.changePassword(currentUser.getUserName(), oldPass, newPass)){
            System.out.println("Đổi password thành công");
        }else{
            System.out.println("Đổi password thất bại");
        }
    }

    private void printChangePassword(){
        System.out.println("====== Đổi mật khẩu ======");
    }

}
