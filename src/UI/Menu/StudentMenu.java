package UI.Menu;

import Controller.AccountController;
import Controller.LopHocPhanController;
import Controller.RegisterCourseController;
import DTO.CurrentUser;
import DTO.LopHocPhanDTO;
import DTO.RegisterCourseDTO;
import DTO.TranscriptDTO;
import UI.InputHelper;
import UI.PrintStatus;
import UI.TablePrinter;
import Utils.CsvWriteException;
import Utils.ScoreUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class StudentMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;
    private final LopHocPhanController lopHocPhanController;
    private final RegisterCourseController registerCourseController;

    public StudentMenu(CurrentUser currentUser, AccountController accountController,
                       LopHocPhanController lopHocPhanController, RegisterCourseController registerCourseController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
        this.lopHocPhanController = lopHocPhanController;
        this.registerCourseController = registerCourseController;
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

    //Ghi file thất bại thì báo lỗi và quay lại menu chính thay vì báo thành công
    public void menu() {
        while (true) {
            try {
                runMenu();
                return;
            } catch (CsvWriteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void runMenu() {
        while (true) {
            printMenu();
            int choice = InputHelper.readMenuChoice(0, 6);
            switch (choice) {
                case 0:
                    return;
                case 1:
                    findOpenLopHocPhan();
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    cancel();
                    break;
                case 4:
                    findRegisteredBySemester();
                    break;
                case 5:
                    findTranscript();
                    break;
                case 6:
                    // đổi mật khẩu
                    printChangePassword();
                    changePassword();
                    break;
            }
        }
    }

    //In các lớp thuộc học kỳ đang MO_DANG_KY, trả về false nếu không có học kỳ mở
    private boolean findOpenLopHocPhan() {
        List<LopHocPhanDTO> lopHocPhanDTOS = lopHocPhanController.findOpenForRegistration(currentUser.getRole());
        if (Objects.isNull(lopHocPhanDTOS)){
            System.out.println("Không có học kì nào đang mở đăng ký");
            return false;
        }

        List<String[]> rows = new ArrayList<>();
        for (LopHocPhanDTO lopHocPhanDTO : lopHocPhanDTOS) {
            rows.add(new String[]{lopHocPhanDTO.getId() , lopHocPhanDTO.getSubjectName(),
                    String.valueOf(lopHocPhanDTO.getSoTinChi()), lopHocPhanDTO.getSemesterName(),
                    lopHocPhanDTO.getLecturerName(),
                    lopHocPhanDTO.getSiSoHienTai() + "/" + lopHocPhanDTO.getSoSiToiDa()});
        }

        TablePrinter.print(new String[]{"Mã lớp học phần", "Tên môn học", "Số tín chỉ", "Tên học kì", "Tên giảng viên",
                "Sĩ số"}, rows);
        return true;
    }

    private void register() {
        while (true) {
            if (!findOpenLopHocPhan()) return;

            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần muốn đăng ký: ");
            PrintStatus.printStatusRegister(registerCourseController.register(currentUser.getUserName(),
                    lopHocPhanID, currentUser));

            if(!InputHelper.confirm("Tiếp tục đăng ký:")){
                return;
            }
        }
    }

    private void cancel() {
        while (true) {
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần muốn hủy: ");
            if (InputHelper.confirm("Bạn muốn hủy đăng ký lớp " + lopHocPhanID)){
                PrintStatus.printStatusCancel(registerCourseController.cancel(currentUser.getUserName(),
                        lopHocPhanID, currentUser));
            }else{
                System.out.println("Đã hủy thao tác");
            }

            if(!InputHelper.confirm("Tiếp tục hủy đăng ký:")){
                return;
            }
        }
    }

    private void findRegisteredBySemester() {
        String semesterName = InputHelper.readRequired("Nhập tên học kì: ");
        List<RegisterCourseDTO> registerCourseDTOS = registerCourseController.findByStudentAndSemesterName(
                currentUser.getUserName(), semesterName, currentUser);
        if (Objects.isNull(registerCourseDTOS)){
            System.out.println("Không tìm thấy học kì");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (RegisterCourseDTO registerCourseDTO : registerCourseDTOS) {
            rows.add(new String[]{registerCourseDTO.getLopHocPhanID(), registerCourseDTO.getSubjectName(),
                    String.valueOf(registerCourseDTO.getSoTinChi()), scoreToText(registerCourseDTO.getDiemChuyenCan()),
                    scoreToText(registerCourseDTO.getDiemGiuaKy()), scoreToText(registerCourseDTO.getDiemCuoiKy())});
        }
        TablePrinter.print(new String[]{"Mã lớp học phần", "Tên môn học", "Số tín chỉ", "Chuyên cần", "Giữa kỳ",
                "Cuối kỳ"}, rows);
    }

    //Ô điểm chưa nhập để trống
    private String scoreToText(BigDecimal score) {
        if (Objects.isNull(score)) return "";
        return score.toPlainString();
    }

    private void findTranscript() {
        String semesterName = InputHelper.readRequired("Nhập tên học kì: ");
        TranscriptDTO transcriptDTO = registerCourseController.findTranscript(currentUser.getUserName(),
                semesterName, currentUser);
        if (Objects.isNull(transcriptDTO)){
            System.out.println("Không tìm thấy học kì");
            return;
        }
        printTranscript(transcriptDTO);
    }

    //Bảng điểm theo học kỳ, cuối bảng là tín chỉ, GPA và xếp loại
    private void printTranscript(TranscriptDTO transcriptDTO) {
        System.out.println("Bảng điểm của " + transcriptDTO.getStudentID() + " - " + transcriptDTO.getStudentName()
                + " - Học kì " + transcriptDTO.getSemesterName());
        List<String[]> rows = new ArrayList<>();
        for (RegisterCourseDTO registerCourseDTO : transcriptDTO.getRows()) {
            rows.add(new String[]{registerCourseDTO.getSubjectID(), registerCourseDTO.getSubjectName(),
                    String.valueOf(registerCourseDTO.getSoTinChi()), registerCourseDTO.getLopHocPhanID(),
                    scoreToText(registerCourseDTO.getDiemChuyenCan()), scoreToText(registerCourseDTO.getDiemGiuaKy()),
                    scoreToText(registerCourseDTO.getDiemCuoiKy()), scoreToText(registerCourseDTO.getTongKet()),
                    scoreToText(registerCourseDTO.getThang4()), registerCourseDTO.getKetQua()});
        }
        TablePrinter.print(new String[]{"Mã môn", "Tên môn", "Số tín chỉ", "Mã lớp học phần", "Chuyên cần",
                "Giữa kỳ", "Cuối kỳ", "Tổng kết (10)", "Thang 4", "Kết quả"}, rows);

        System.out.println("Tổng tín chỉ đăng ký trong kì: " + transcriptDTO.getTongTinChiDangKy());
        System.out.println("GPA học kì: " + gpaToText(transcriptDTO.getGpaHocKy())
                + " - Xếp loại: " + ScoreUtil.xepLoai(transcriptDTO.getGpaHocKy()));
        System.out.println("GPA tích lũy: " + gpaToText(transcriptDTO.getGpaTichLuy())
                + " - Xếp loại: " + ScoreUtil.xepLoai(transcriptDTO.getGpaTichLuy()));
        System.out.println("Tổng tín chỉ tích lũy: " + transcriptDTO.getTinChiTichLuy());
    }

    private String gpaToText(BigDecimal gpa) {
        if (Objects.isNull(gpa)) return "Chưa có";
        return gpa.toPlainString();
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
