package UI.Menu;

import Controller.AccountController;
import Controller.LopHocPhanController;
import Controller.RegisterCourseController;
import DTO.*;
import UI.InputHelper;
import UI.PrintStatus;
import UI.TablePrinter;
import Utils.CsvWriteException;
import Utils.ScoreUtil;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class LecturerMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;
    private final LopHocPhanController lopHocPhanController;
    private final RegisterCourseController registerCourseController;

    public LecturerMenu(CurrentUser currentUser, AccountController accountController,
                        LopHocPhanController lopHocPhanController, RegisterCourseController registerCourseController) {
        this.currentUser = currentUser;
        this.accountController = accountController;
        this.lopHocPhanController = lopHocPhanController;
        this.registerCourseController = registerCourseController;
    }
    private void printMenu() {
        System.out.println("====== MENU GIẢNG VIÊN ======");
        System.out.println("1. Xem lớp học phần dạy theo học kỳ");
        System.out.println("2. Xem danh sách sinh viên của lớp");
        System.out.println("3. Nhập, sửa điểm");
        System.out.println("4. Thống kê điểm lớp");
        System.out.println("5. Xem bảng điểm sinh viên");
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
                    findTeachingBySemester();
                    break;
                case 2:
                    findStudentsOfClass();
                    break;
                case 3:
                    updateScore();
                    break;
                case 4:
                    findStatistic();
                    break;
                case 5:
                    findTranscript();
                    break;
                case 6:
                    printChangePassword();
                    changePassword();
                    break;
            }
        }
    }
    private void findTranscript() {
        String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
        String semesterName = InputHelper.readRequired("Nhập tên học kì: ");
        TranscriptDTO transcriptDTO = registerCourseController.findTranscript(studentID, semesterName, currentUser);
        if (Objects.isNull(transcriptDTO)){
            System.out.println("Không tìm thấy sinh viên hoặc học kì");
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
        System.out.println("GPA học kì: " + ScoreUtil.gpaToText(transcriptDTO.getGpaHocKy())
                + " - Xếp loại: " + ScoreUtil.xepLoai(transcriptDTO.getGpaHocKy()));
        System.out.println("GPA tích lũy: " + ScoreUtil.gpaToText(transcriptDTO.getGpaTichLuy())
                + " - Xếp loại: " + ScoreUtil.xepLoai(transcriptDTO.getGpaTichLuy()));
        System.out.println("Tổng tín chỉ tích lũy: " + transcriptDTO.getTinChiTichLuy());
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

    //Nhập, sửa 3 cột điểm cho sinh viên trong một lớp học phần
    private void updateScore() {
        String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
        //Kiểm tra quyền và trạng thái học kỳ trước khi nhập điểm từng sinh viên
        int checkStatus = registerCourseController.checkUpdateScore(lopHocPhanID, currentUser);
        if (checkStatus == 1){
            System.out.println("Không tìm thấy lớp học phần");
            return;
        }
        if (checkStatus != 6){
            PrintStatus.printStatusUpdateScore(checkStatus);
            return;
        }
        while (true) {
            List<RegisterCourseDTO> registerCourseDTOS = registerCourseController.findByLopHocPhanID(lopHocPhanID,
                    currentUser);
            if (Objects.isNull(registerCourseDTOS)){
                System.out.println("Không tìm thấy lớp học phần hoặc bạn không dạy lớp này");
                return;
            }
            printClassScoreTable(registerCourseDTOS);

            String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
            RegisterCourseDTO current = null;
            for (RegisterCourseDTO registerCourseDTO : registerCourseDTOS) {
                if (registerCourseDTO.getStudentID().equals(studentID)) current = registerCourseDTO;
            }

            if (Objects.isNull(current)){
                System.out.println("Sinh viên không có trong lớp học phần này");
            }else{
                System.out.println("Enter để giữ điểm cũ, nhập - để xóa về chưa nhập");
                BigDecimal diemChuyenCan = InputHelper.readScoreOrKeep("Chuyên cần", current.getDiemChuyenCan());
                BigDecimal diemGiuaKy = InputHelper.readScoreOrKeep("Giữa kỳ", current.getDiemGiuaKy());
                BigDecimal diemCuoiKy = InputHelper.readScoreOrKeep("Cuối kỳ", current.getDiemCuoiKy());
                PrintStatus.printStatusUpdateScore(registerCourseController.updateScore(studentID, lopHocPhanID,
                        diemChuyenCan, diemGiuaKy, diemCuoiKy, currentUser));
            }

            if (!InputHelper.confirm("Tiếp tục nhập điểm lớp " + lopHocPhanID + ":")){
                return;
            }
        }
    }

    //Bảng sinh viên của lớp học phần kèm điểm
    private void printClassScoreTable(List<RegisterCourseDTO> registerCourseDTOS) {
        List<String[]> rows = new ArrayList<>();
        for (RegisterCourseDTO registerCourseDTO : registerCourseDTOS) {
            rows.add(new String[]{registerCourseDTO.getStudentID(), registerCourseDTO.getStudentName(),
                    scoreToText(registerCourseDTO.getDiemChuyenCan()), scoreToText(registerCourseDTO.getDiemGiuaKy()),
                    scoreToText(registerCourseDTO.getDiemCuoiKy()), scoreToText(registerCourseDTO.getTongKet()),
                    scoreToText(registerCourseDTO.getThang4()), registerCourseDTO.getKetQua()});
        }
        TablePrinter.print(new String[]{"Mã sinh viên", "Họ tên", "Chuyên cần", "Giữa kỳ", "Cuối kỳ", "Tổng kết",
                "Thang 4", "Kết quả"}, rows);
    }

    //Ô điểm chưa nhập để trống
    private String scoreToText(BigDecimal score) {
        if (Objects.isNull(score)) return "";
        return score.toPlainString();
    }

    private void findTeachingBySemester() {
        String semesterName = InputHelper.readRequired("Nhập tên học kì: ");
        List<LopHocPhanDTO> lopHocPhanDTOS = lopHocPhanController.findTeachingBySemesterName(semesterName, currentUser);
        if (Objects.isNull(lopHocPhanDTOS)){
            System.out.println("Không tìm thấy học kì");
            return;
        }

        List<String[]> rows = new ArrayList<>();
        for (LopHocPhanDTO lopHocPhanDTO : lopHocPhanDTOS) {
            rows.add(new String[]{lopHocPhanDTO.getId(), lopHocPhanDTO.getSubjectName(),
                    String.valueOf(lopHocPhanDTO.getSoTinChi()), lopHocPhanDTO.getSemesterName(),
                    lopHocPhanDTO.getSiSoHienTai() + "/" + lopHocPhanDTO.getSoSiToiDa()});
        }
        TablePrinter.print(new String[]{"Mã lớp học phần", "Tên môn học", "Số tín chỉ", "Tên học kì", "Sĩ số"}, rows);
    }

    private void findStudentsOfClass() {
        String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
        List<RegisterCourseDTO> registerCourseDTOS = registerCourseController.findByLopHocPhanID(lopHocPhanID,
                currentUser);
        if (Objects.isNull(registerCourseDTOS)){
            System.out.println("Không tìm thấy lớp học phần hoặc bạn không dạy lớp này");
            return;
        }
        printClassScoreTable(registerCourseDTOS);
    }

    //Thống kê điểm tổng kết của lớp, chỉ tính sinh viên đã đủ điểm
    private void findStatistic() {
        String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
        ClassStatisticDTO classStatisticDTO = registerCourseController.findStatistic(lopHocPhanID, currentUser);
        if (Objects.isNull(classStatisticDTO)){
            System.out.println("Không tìm thấy lớp học phần hoặc bạn không dạy lớp này");
            return;
        }

        System.out.println("Lớp " + classStatisticDTO.getLopHocPhanID() + ": " + classStatisticDTO.getSoDuDiem()
                + "/" + classStatisticDTO.getSoSinhVien() + " sinh viên đã đủ điểm");
        if (classStatisticDTO.getSoDuDiem() == 0){
            System.out.println("Chưa có sinh viên nào đủ điểm");
            return;
        }
        System.out.println("Điểm tổng kết trung bình: " + classStatisticDTO.getTrungBinh().toPlainString());
        System.out.println("Điểm cao nhất: " + classStatisticDTO.getCaoNhat().toPlainString());
        System.out.println("Điểm thấp nhất: " + classStatisticDTO.getThapNhat().toPlainString());
        System.out.println("Số sinh viên rớt: " + classStatisticDTO.getSoRot());
    }
}
