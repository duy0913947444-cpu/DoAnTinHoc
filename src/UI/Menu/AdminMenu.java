package UI.Menu;

import Controller.AccountController;
import Controller.FacultyController;
import Controller.LopSinhHoatController;
import DTO.CurrentUser;
import Entity.Faculty;
import UI.InputHelper;
import UI.PrintStatus;
import UI.TablePrinter;

import java.util.ArrayList;
import java.util.List;

public class AdminMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;
    private final FacultyController facultyController;
    private final LopSinhHoatController lopSinhHoatController;

    public AdminMenu(CurrentUser currentUser, AccountController accountController, FacultyController facultyController,
                     LopSinhHoatController lopSinhHoatController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
        this.facultyController = facultyController;
        this.lopSinhHoatController = lopSinhHoatController;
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
                    manageFalcuty();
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

    private void manageFalcuty() {
        while(true){
            printCrudMenu("Khoa");
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllFaculty();
                    break;
                case 2:
                    createFaculty();
                    break;
                case 3:
                    updateFalcuty();
                    break;
                case 4:
                    deleteFalcuty();
            }
        }
    }

    private void deleteFalcuty() {
        while(true){
            String falcutyID = InputHelper.readRequired("Nhập ID khoa: ");
            int status = facultyController.deleteFalcuty(falcutyID, currentUser.getRole());

            PrintStatus.printStatusDelete(status, "khoa");

            System.out.println("Tiếp tục xóa khoa: 1.Y | 2.N");
            if(InputHelper.readMenuChoice(1,2) == 2){
                return;
            }
        }
    }


    private void updateFalcuty() {
        while(true){
            Faculty updateFaculty = new Faculty();
            updateFaculty.setId(InputHelper.readRequired("Nhập ID khoa: "));
            updateFaculty.setName(InputHelper.readRequired("Nhập tên khoa: "));
            if (facultyController.updateFalcuty(updateFaculty, currentUser.getRole())){
                System.out.println("Cập nhật khoa thành công");
            }else{
                System.out.println("Cập nhật khoa thất bại");
            }
            System.out.println("Tiếp tục Cập nhật khoa: 1.Y | 2.N");
            if(InputHelper.readMenuChoice(1,2) == 2){
                return;
            }
        }
    }

    private void createFaculty() {
        while(true){
            Faculty faculty = new Faculty();
            faculty.setId(InputHelper.readRequired("Nhập ID của khoa: "));
            faculty.setName(InputHelper.readRequired("Nhập tên khoa: "));
            if (facultyController.createFaculty(faculty, currentUser.getRole())){
                System.out.println("Tạo khoa thành công");
            }else{
                System.out.println("Tạo khoa thất bại");
            }
            System.out.println("Tiếp tục tạo khoa: 1.Y | 2.N");
            if(InputHelper.readMenuChoice(1,2) == 2){
                return;
            }
        }
    }

    private void findAllFaculty() {
        List<String[]> rows = new ArrayList<>();
        for (Faculty faculty : facultyController.findAll(currentUser.getRole())) {
            rows.add(new String[]{faculty.getId() ,faculty.getName()});
        }
        TablePrinter.print(new String[]{"Mã khoa", "Tên khoa"}, rows);
    }

    private void printCrudMenu(String title) {
        System.out.println("====== QUẢN LÝ " + title + " ======");
        System.out.println("1. Xem danh sách");
        System.out.println("2. Thêm");
        System.out.println("3. Sửa");
        System.out.println("4. Xóa");
        System.out.println("0. Quay lại");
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
