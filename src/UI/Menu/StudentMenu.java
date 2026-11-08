package UI.Menu;

import Controller.AccountController;
import DTO.CurrentUser;
import UI.InputHelper;

public class StudentMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;

    public StudentMenu(CurrentUser currentUser, AccountController accountController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
    }

    private void printMenu() {
        System.out.println("====== MENU SINH VIÊN ======");
        System.out.println("1. Xem lớp học phần đang mở đăng ký");
        System.out.println("2. Đăng ký lớp học phần");
        System.out.println("3. Hủy đăng ký");
        System.out.println("4. Xem lớp đã đăng ký theo học kỳ");
        System.out.println("5. Xem bảng điểm và GPA");
        System.out.println("6. Đổi mật khẩu");
        System.out.println("0. Đăng xuất");
    }

    public void menu() {
        while (true) {
            printMenu();
            int choice = InputHelper.readMenuChoice(0, 6);
            switch (choice) {
                case 0:
                    return;
                case 1:
                    // in các lớp thuộc học kỳ đang MO_DANG_KY
                    break;
                case 2:
                    // in lớp đang mở, hỏi mã lớp rồi đăng ký
                    break;
                case 3:
                    // in lớp đã đăng ký trong kỳ mở, hỏi mã lớp rồi hủy
                    break;
                case 4:
                    // hỏi mã học kỳ, in các lớp đã đăng ký
                    break;
                case 5:
                    // hỏi mã học kỳ, in bảng điểm, GPA, tín chỉ, xếp loại
                    break;
                case 6:
                    // đổi mật khẩu
                    printChangePassword();
                    changePassword();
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
