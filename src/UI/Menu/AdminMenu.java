package UI.Menu;

import Controller.AccountController;
import DTO.CurrentUser;
import UI.InputHelper;

public class AdminMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;

    public AdminMenu(CurrentUser currentUser, AccountController accountController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
    }

    private void printMainMenu() {
        System.out.println("====== MENU ADMIN ======");
        System.out.println("1. Quản lý khoa");
        System.out.println("2. Quản lý lớp sinh hoạt");
        System.out.println("3. Quản lý sinh viên");
        System.out.println("4. Quản lý giảng viên");
        System.out.println("5. Quản lý môn học");
        System.out.println("6. Quản lý học kỳ");
        System.out.println("7. Quản lý lớp học phần");
        System.out.println("8. Đăng ký, hủy đăng ký thay sinh viên");
        System.out.println("9. Nhập, sửa điểm");
        System.out.println("10. Xem bảng điểm sinh viên");
        System.out.println("11. Tìm kiếm, liệt kê");
        System.out.println("12. Quản lý tài khoản");
        System.out.println("13. Đổi mật khẩu");
        System.out.println("0. Đăng xuất");
    }
    public void menu(){
        while(true){
            printMainMenu();
            int choice = InputHelper.readMenuChoice(0,13);
            switch (choice){
                case 0:
                    return;
                case 1:
                    printCrudMenu("Khoa");
                    break;
                case 2:
                    printCrudMenu("lớp sinh hoạt");
                    break;
                case 3:
                    printCrudMenu("sinh viên");
                    break;
                case 4:
                    printCrudMenu("giảng viên");
                    break;
                case 5:
                    printCrudMenu("môn học");
                    break;
                case 6:
                    printSemesterMenu();
                    break;
                case 7:
                    printLopHocPhanMenu();
                    break;
                case 8:
                    printRegistrationMenu();
                    break;
                case 9:
                    // Nhập, sửa điểm
                    break;
                case 10:
                    // Xem bảng điểm sinh viên
                    break;
                case 11:
                    printSearchMenu();
                    break;
                case 12:
                    printAccountMenu();
                    break;
                case 13:
                    // Đổi mật khẩu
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
            System.out.println("Change password thành công");
        }else{
            System.out.println("Change password thất bại");
        }
    }

    private void printChangePassword(){
        System.out.println("====== Đổi mật khẩu ======");
    }
    private void printCrudMenu(String title) {
        System.out.println("====== QUẢN LÝ " + title + " ======");
        System.out.println("1. Xem danh sách");
        System.out.println("2. Thêm");
        System.out.println("3. Sửa");
        System.out.println("4. Xóa");
        System.out.println("0. Quay lại");
    }
    private void printSemesterMenu() {
        System.out.println("====== QUẢN LÝ HỌC KỲ ======");
        System.out.println("1. Xem danh sách");
        System.out.println("2. Tạo học kỳ");
        System.out.println("3. Sửa học kỳ");
        System.out.println("4. Chuyển trạng thái");
        System.out.println("0. Quay lại");
    }

    private void printLopHocPhanMenu() {
        System.out.println("====== QUẢN LÝ LỚP HỌC PHẦN ======");
        System.out.println("1. Xem theo học kỳ");
        System.out.println("2. Mở lớp");
        System.out.println("3. Gán giảng viên");
        System.out.println("4. Đặt sĩ số tối đa");
        System.out.println("5. Xóa lớp");
        System.out.println("0. Quay lại");
    }

    private void printRegistrationMenu() {
        System.out.println("====== ĐĂNG KÝ THAY SINH VIÊN ======");
        System.out.println("1. Đăng ký lớp học phần");
        System.out.println("2. Hủy đăng ký");
        System.out.println("0. Quay lại");
    }

    private void printSearchMenu() {
        System.out.println("====== TÌM KIẾM, LIỆT KÊ ======");
        System.out.println("1. Tìm sinh viên theo mã hoặc họ tên");
        System.out.println("2. Liệt kê sinh viên theo lớp sinh hoạt");
        System.out.println("3. Liệt kê sinh viên theo khoa");
        System.out.println("4. Liệt kê lớp học phần theo học kỳ");
        System.out.println("0. Quay lại");
    }

    private void printAccountMenu() {
        System.out.println("====== QUẢN LÝ TÀI KHOẢN ======");
        System.out.println("1. Xem danh sách tài khoản");
        System.out.println("2. Mở khóa tài khoản");
        System.out.println("3. Đặt lại mật khẩu");
        System.out.println("0. Quay lại");
    }
}
