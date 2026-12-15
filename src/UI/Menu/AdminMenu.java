package UI.Menu;

import Controller.*;
import DTO.*;
import Entity.Faculty;
import Entity.Semester;
import Enums.PersonStatus;
import Enums.SemesterStatus;
import UI.InputHelper;
import UI.PrintStatus;
import UI.TablePrinter;
import Utils.CsvWriteException;
import Utils.ScoreUtil;
import Utils.Validate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public class AdminMenu {
    private final CurrentUser currentUser;
    private final AccountController accountController;
    private final FacultyController facultyController;
    private final LopSinhHoatController lopSinhHoatController;
    private final StudentController studentController;
    private final LecturerController lecturerController;
    private final SubjectController subjectController;
    private final SemesterController semesterController;
    private final LopHocPhanController lopHocPhanController;
    private final RegisterCourseController registerCourseController;

    public AdminMenu(CurrentUser currentUser, AccountController accountController, FacultyController facultyController,
                     LopSinhHoatController lopSinhHoatController, StudentController studentController, LecturerController lecturerController,
                     SubjectController subjectController, SemesterController semesterController, LopHocPhanController lopHocPhanController, RegisterCourseController registerCourseController) {
        this.currentUser = currentUser;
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
        while (true) {
            try {
                runMenu();
                return;
            } catch (CsvWriteException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void runMenu(){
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
                    manageLopSinhHoat();
                    break;
                case 3:
                    manageStudent();
                    break;
                case 4:
                    manageLecturer();
                    break;
                case 5:
                    manageSubject();
                    break;
                case 6:
                    manageSemester();
                    break;
                case 7:
                    manageLopHocPhan();
                    break;
                case 8:
                    manageRegistration();
                    break;
                case 9:
                    updateScore();
                    break;
                case 10:
                    findTranscript();
                    break;
                case 11:
                    manageSearch();
                    break;
                case 12:
                    manageAccount();
                    break;
                case 13:
                    // Đổi mật khẩu
                    printChangePassword();
                    changePassword();
                    break;
            }
        }
    }

    private void manageLopHocPhan() {
        while(true){
            printLopHocPhanMenu();
            int choice = InputHelper.readMenuChoice(0,6);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findLopHocPhanBySemester();
                    break;
                case 2:
                    createLopHocPhan();
                    break;
                case 3:
                    assignLecturer();
                    break;
                case 4:
                    setSoSiToiDa();
                    break;
                case 5:
                    deleteLopHocPhan();
                    break;
                case 6:
                    findStudentsOfClass();
                    break;
            }
        }
    }
    private void manageRegistration() {
        while(true){
            printRegistrationMenu();
            int choice = InputHelper.readMenuChoice(0,2);
            switch (choice){
                case 0:
                    return;
                case 1:
                    registerForStudent();
                    break;
                case 2:
                    cancelForStudent();
                    break;
            }
        }
    }

    private void registerForStudent() {
        while(true){
            List<LopHocPhanDTO> lopHocPhanDTOS = lopHocPhanController.findOpenForRegistration(currentUser.getRole());
            if (Objects.isNull(lopHocPhanDTOS)){
                System.out.println("Không có học kì nào đang mở đăng ký");
                return;
            }
            printLopHocPhanTable(lopHocPhanDTOS);

            String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
            PrintStatus.printStatusRegister(registerCourseController.register(studentID, lopHocPhanID, currentUser));

            if(!InputHelper.confirm("Tiếp tục đăng ký thay sinh viên:")){
                return;
            }
        }
    }

    private void cancelForStudent() {
        while(true){
            String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
            if (InputHelper.confirm("Bạn muốn hủy đăng ký lớp " + lopHocPhanID + " của sinh viên " + studentID)){
                PrintStatus.printStatusCancel(registerCourseController.cancel(studentID, lopHocPhanID, currentUser));
            }else{
                System.out.println("Đã hủy thao tác");
            }

            if(!InputHelper.confirm("Tiếp tục hủy đăng ký thay sinh viên:")){
                return;
            }
        }
    }

    private void deleteLopHocPhan() {
        while (true) {
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
            if (InputHelper.confirm("Bạn muốn xóa lớp học phần có ID: " + lopHocPhanID)) {
                int status = lopHocPhanController.deleteLopHocPhan(lopHocPhanID, currentUser.getRole());
                PrintStatus.printStatusDelete(status, "lớp học phần");
            } else {
                System.out.println("Đã hủy xóa");
            }
            if (!InputHelper.confirm("Tiếp tục xóa lớp học phần:")) {
                return;
            }
        }
    }
    private void assignLecturer() {
        while(true){
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
            LopHocPhanDTO lopHocPhanDTO = lopHocPhanController.findByID(lopHocPhanID, currentUser.getRole());
            if (Objects.isNull(lopHocPhanDTO)){
                System.out.println("Không tìm thấy ID lớp học phần");
            }else{
                System.out.println("Giảng viên hiện tại: " + lopHocPhanDTO.getLecturerID() + " - "
                        + lopHocPhanDTO.getLecturerName());
                findLecturerByName();
                String lecturerID = InputHelper.readRequired("Nhập ID giảng viên mới: ");

                if (lopHocPhanController.assignLecturer(lopHocPhanID, lecturerID, currentUser.getRole())){
                    System.out.println("Gán giảng viên thành công");
                }else{
                    System.out.println("Gán giảng viên thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục gán giảng viên:")){
                return;
            }
        }
    }

    private void setSoSiToiDa() {
        while(true){
            String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
            LopHocPhanDTO lopHocPhanDTO = lopHocPhanController.findByID(lopHocPhanID, currentUser.getRole());
            if (Objects.isNull(lopHocPhanDTO)){
                System.out.println("Không tìm thấy ID lớp học phần");
            }else{
                System.out.println("Sĩ số tối đa hiện tại: " + lopHocPhanDTO.getSoSiToiDa());
                int soSiToiDa = InputHelper.readInt("Nhập sĩ số tối đa mới: ", 1, 150);

                if (lopHocPhanController.setSoSiToiDa(lopHocPhanID, soSiToiDa, currentUser.getRole())){
                    System.out.println("Đặt sĩ số tối đa thành công");
                }else{
                    System.out.println("Đặt sĩ số tối đa thất bại (sĩ số không được nhỏ hơn số sinh viên đã đăng ký)");
                }
            }
            if(!InputHelper.confirm("Tiếp tục đặt sĩ số tối đa:")){
                return;
            }
        }
    }

    private void createLopHocPhan() {
        while(true){
            LopHocPhanDTO lopHocPhanDTO = new LopHocPhanDTO();
            lopHocPhanDTO.setSubjectName(InputHelper.readRequired("Nhập tên tên môn học: "));
            lopHocPhanDTO.setSemesterName(InputHelper.readRequired("Nhập tên học kì: "));
            //
            findLecturerByName();
            lopHocPhanDTO.setLecturerID(InputHelper.readRequired("Nhập ID giảng viên: "));
            lopHocPhanDTO.setSoSiToiDa(InputHelper.readInt("Nhập sĩ số tối đa: ", 0, 150));

            if (lopHocPhanController.createLopHocPhan(lopHocPhanDTO, currentUser.getRole())){
                System.out.println("Tạo lớp học phần thành công, mã: " +
                        lopHocPhanDTO.getId());
            }else{
                System.out.println("Tạo lớp học phần thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo lớp học phần:")){
                return;
            }
        }
    }
    private void findLecturerByName(){
        String lecturerName = InputHelper.readRequired("Nhập tên giảng viên: ");
        List<LecturerDTO> lecturerDTOS = lecturerController.findLecturerByName(lecturerName, currentUser.getRole());

        List<String[]> rows = new ArrayList<>();
        for (LecturerDTO lecturerDTO : lecturerDTOS) {
            //Giảng viên đã xóa mềm không hiện trong danh sách chọn
            if (PersonStatus.DA_XOA.equals(lecturerDTO.getStatus())) continue;
            rows.add(new String[]{lecturerDTO.getId(), lecturerDTO.getFullName(), lecturerDTO.getDOB().format(Validate.DATE_FORMAT),
                    lecturerDTO.getGender().toString(), lecturerDTO.getEmail(), lecturerDTO.getPhoneNumber(),
                    lecturerDTO.getFacultyName(), lecturerDTO.getStatus().toString()});
        }
        TablePrinter.print(new String[]{"Mã giảng viên", "Tên giảng viên", "Ngày sinh", "Giới tính", "Email", "Số điện thoại",
                "Khoa", "Trạng thái"}, rows);
    }

    private void findLopHocPhanBySemester() {
        String semesterName = InputHelper.readRequired("Nhập tên học kì: ");
        List<LopHocPhanDTO> lopHocPhanDTOS = lopHocPhanController.findBySemesterName(semesterName, currentUser.getRole());
        if (Objects.isNull(lopHocPhanDTOS)){
            System.out.println("Không tìm thấy học kì");
            return;
        }

        printLopHocPhanTable(lopHocPhanDTOS);
    }

    //Bảng lớp học phần kèm sĩ số hiện tại / sĩ số tối đa
    private void printLopHocPhanTable(List<LopHocPhanDTO> lopHocPhanDTOS) {
        List<String[]> rows = new ArrayList<>();
        for (LopHocPhanDTO lopHocPhanDTO : lopHocPhanDTOS) {
            rows.add(new String[]{lopHocPhanDTO.getId() , lopHocPhanDTO.getSubjectName(),
            String.valueOf(lopHocPhanDTO.getSoTinChi()), lopHocPhanDTO.getSemesterName(), lopHocPhanDTO.getLecturerName(),
            lopHocPhanDTO.getSiSoHienTai() + "/" + lopHocPhanDTO.getSoSiToiDa()});
        }
        TablePrinter.print(new String[]{"Mã lớp học phần", "Tên môn học", "Số tín chỉ", "Tên học kì", "Tên giảng viên",
                "Sĩ số"}, rows);
    }

    private void manageSemester() {
        while(true){
            printSemesterMenu();
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllSemester();
                    break;
                case 2:
                    createSemester();
                    break;
                case 3:
                    updateSemester();
                    break;
                case 4:
                    changeSemesterStatus();
                    break;
            }
        }
    }

    private void changeSemesterStatus() {
        while (true) {
            String semesterID = InputHelper.readRequired("Nhập ID học kì: ");
            Semester semester = semesterController.findByID(semesterID, currentUser.getRole());
            if (Objects.nonNull(semester) && SemesterStatus.DANG_HOC.equals(semester.getStatus())) {
                printMissingScoreWarning(semesterID);
            }
            if (Objects.isNull(semester)) {
                System.out.println("Không tìm thấy học kì");
            } else if (InputHelper.confirm("Chuyển học kì " + semesterID + " từ " + semester.getStatus()
                    + " sang trạng thái kế tiếp")) {
                int changeStatus = semesterController.changeStatus(semesterID, currentUser.getRole());

                PrintStatus.printStatusChangeSemesterStatus(changeStatus);
            } else {
                System.out.println("Đã hủy");
            }
            if (!InputHelper.confirm("Tiếp tục chuyển trạng thái:")) {
                return;
            }
        }
    }

    private void updateSemester() {
        while(true){
            String semesterID = InputHelper.readRequired("Nhập ID học kì: ");
            Semester semester = semesterController.findByID(semesterID, currentUser.getRole());
            if (Objects.isNull(semester)){
                System.out.println("Không tìm thấy ID học kì");
            }else{
                //ko có DTO
                Semester input = new Semester();
                input.setId(semester.getId());
                input.setName(InputHelper.readOptional("Nhập tên học kì ", semester.getName()));
                input.setDateStart(InputHelper.readDate("Nhập ngày bắt đầu: "));
                input.setDateFinish(InputHelper.readDate("Nhập ngày kết thúc: "));
                if (semesterController.updateSemester(input, currentUser.getRole())){
                    System.out.println("Cập nhật học kì thành công");
                }else{
                    System.out.println("Cập nhật học kì thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục cập nhật học kì:")){
                return;
            }
        }
    }
    private SemesterStatus getSemesterStatus(){
        switch (InputHelper.readMenuChoice(1,4)){
            case 1:
                return SemesterStatus.CHUA_MO;
            case 2:
                return SemesterStatus.MO_DANG_KY;
            case 3:
                return SemesterStatus.DANG_HOC;
            default:
                return SemesterStatus.DA_KET_THUC;
        }
    }

    private void createSemester() {
        while(true){
            Semester semester = new Semester();
            semester.setId(InputHelper.readRequired("Nhập ID học kì (dạng năm-kì, ví dụ 2026-1): "));
            semester.setName(InputHelper.readRequired("Nhập tên học kì: "));
            semester.setDateStart(InputHelper.readDate("Nhập ngày bắt đầu: "));
            semester.setDateFinish( InputHelper.readDate("Nhập ngày kết thúc: "));
            semester.setStatus(SemesterStatus.CHUA_MO);

            if (semesterController.createSemester(semester, currentUser.getRole())){
                System.out.println("Tạo học kì thành công");
            }else{
                System.out.println("Tạo học kì thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo học kì:")){
                return;
            }
        }
    }

    private void findAllSemester() {
        List<String[]> rows = new ArrayList<>();
        for (Semester semester : semesterController.findAll(currentUser.getRole())) {
            rows.add(new String[]{semester.getId() ,semester.getName(), semester.getDateStart().format(Validate.DATE_FORMAT),
                    semester.getDateFinish().format(Validate.DATE_FORMAT), semester.getStatus().toString()});
        }
        TablePrinter.print(new String[]{"Mã học kì", "Tên học kì", "Ngày bắt đầu", "Ngày kết thúc",
                "Trạng thái"}, rows);
    }

    private void manageSubject() {
        while(true){
            printCrudMenu("môn học");
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllSubject();
                    break;
                case 2:
                    createSubject();
                    break;
                case 3:
                    updateSubject();
                    break;
                case 4:
                    deleteSubject();
                    break;
            }
        }
    }

    private void deleteSubject() {
        while(true){
            String subjectID = InputHelper.readRequired("Nhập ID môn học: ");
            if (InputHelper.confirm("Bạn muốn xóa môn học có ID: " + subjectID)){
                int status = subjectController.deleteSubject(subjectID, currentUser.getRole());
                if (status == 2){
                    System.out.println("Môn học còn lớp học phần, không xóa được");
                }else{
                    PrintStatus.printStatusDelete(status, "môn học");
                }
            }else{
                System.out.println("Đã hủy xóa");
            }

            if(!InputHelper.confirm("Tiếp tục xóa môn học:")){
                return;
            }
        }
    }

    private void updateSubject() {
        while(true){
            String subjectID = InputHelper.readRequired("Nhập ID môn học: ");
            SubjectDTO subjectDTO = subjectController.findByID(subjectID, currentUser.getRole());
            if (Objects.isNull(subjectDTO)){
                System.out.println("Không tìm thấy ID môn học");
            }else{
                subjectDTO.setName(InputHelper.readOptional("Nhập tên môn học ", subjectDTO.getName()));
                subjectDTO.setSoTinChi(InputHelper.readInt("Số tín chỉ (1-6): ", 1, 6));
                subjectDTO.setFacultyName(InputHelper.readOptional("Nhập khoa:", subjectDTO.getFacultyName()));
                subjectDTO.setDungChung(InputHelper.readInt("Số dùng chung (0-1): ", 0, 1));
                if (subjectController.updateSubject(subjectDTO, currentUser.getRole())){
                    System.out.println("Cập nhật môn học thành công");
                }else{
                    System.out.println("Cập nhật môn học thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục cập nhật môn học:")){
                return;
            }
        }
    }

    private void createSubject() {
        while(true){
            SubjectDTO subjectDTO = new SubjectDTO();
            subjectDTO.setId(InputHelper.readRequired("Nhập ID môn học: "));
            subjectDTO.setName(InputHelper.readRequired("Nhập tên môn học: "));
            subjectDTO.setSoTinChi(InputHelper.readInt("Nhập số tín chỉ: ",1,6));
            subjectDTO.setFacultyName(InputHelper.readRequired("Nhập tên khoa: "));
            subjectDTO.setDungChung(InputHelper.readInt("Môn có dùng chung không (1.Có | 0.Không): ",0,1));

            if (subjectController.createSubject(subjectDTO, currentUser.getRole())){
                System.out.println("Tạo môn học thành công");
            }else{
                System.out.println("Tạo môn học thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo môn học:")){
                return;
            }
        }
    }

    private void findAllSubject() {
        List<String[]> rows = new ArrayList<>();
        for (SubjectDTO subjectDTO : subjectController.findAll(currentUser.getRole())) {
            rows.add(new String[]{subjectDTO.getId() ,subjectDTO.getName(), subjectDTO.getSoTinChi().toString(),
                        subjectDTO.getFacultyName(), subjectDTO.getDungChung().toString()});
        }
        TablePrinter.print(new String[]{"Mã môn học", "Tên môn học", "Số tín chỉ", "Tên khoa", "Dùng chung"}, rows);

    }

    private void manageLecturer() {
        while(true){
            printCrudMenu("giảng viên");
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllLecturer();
                    break;
                case 2:
                    createLecturer();
                    break;
                case 3:
                    updateLecturer();
                    break;
                case 4:
                    deleteLecturer();
                    break;
            }
        }
    }

    private void deleteLecturer() {
        while(true){
            String lecturerID = InputHelper.readRequired("Nhập ID giảng viên: ");
            if (InputHelper.confirm("Bạn muốn xóa giảng viên có ID: " + lecturerID)){
                int status = lecturerController.deleteLecturer(lecturerID, currentUser.getRole());
                if (status == 2){
                    System.out.println("Giảng viên còn dạy lớp học phần chưa kết thúc, hãy gán giảng viên khác trước");
                }else{
                    PrintStatus.printStatusDelete(status, "giảng viên");
                }
            }else{
                System.out.println("Đã hủy xóa");
            }

            if(!InputHelper.confirm("Tiếp tục xóa giảng viên:")){
                return;
            }
        }
    }

    private void updateLecturer() {
        while(true){
            String lecturerID = InputHelper.readRequired("Nhập ID giảng viên: ");
            LecturerDTO lecturerDTO = lecturerController.findByID(lecturerID, currentUser.getRole());
            if (Objects.isNull(lecturerDTO)){
                System.out.println("Không tìm thấy ID giảng viên");
            }else{
                lecturerDTO.setFullName(InputHelper.readOptional("Nhập tên giảng viên ", lecturerDTO.getFullName()));
                lecturerDTO.setDOB(InputHelper.readBirthDate("Nhập ngày sinh (dd/MM/yyyy): "));
                lecturerDTO.setGender(InputHelper.readGender());
                lecturerDTO.setEmail(InputHelper.readOptional("Nhập email ", lecturerDTO.getEmail()));
                lecturerDTO.setPhoneNumber(InputHelper.readOptional("Nhập số điện thoại ", lecturerDTO.getPhoneNumber()));
                lecturerDTO.setFacultyName(InputHelper.readOptional("Nhập tên khoa ", lecturerDTO.getFacultyName()));
                if (lecturerController.updateLecturer(lecturerDTO, currentUser.getRole())){
                    System.out.println("Cập nhật giảng viên thành công");
                }else{
                    System.out.println("Cập nhật giảng viên thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục cập nhật giảng viên:")){
                return;
            }
        }
    }

    private void createLecturer() {
        while(true){

            LecturerDTO lecturerDTO = new LecturerDTO();
            lecturerDTO.setId(InputHelper.readRequired("Nhập ID giảng viên: "));
            lecturerDTO.setFullName(InputHelper.readRequired("Nhập tên giảng viên: "));
            lecturerDTO.setDOB(InputHelper.readBirthDate("Nhập ngày sinh (dd/MM/yyyy): "));
            lecturerDTO.setGender(InputHelper.readGender());
            lecturerDTO.setEmail(InputHelper.readEmail("Nhập email: "));
            lecturerDTO.setPhoneNumber(InputHelper.readPhone("Nhập số điện thoại: "));
            lecturerDTO.setFacultyName(InputHelper.readRequired("Nhập tên khoa: "));
            lecturerDTO.setStatus(PersonStatus.DANG_HOAT_DONG);

            if (lecturerController.createLecturer(lecturerDTO, currentUser.getRole())){
                System.out.println("Tạo giảng viên thành công");
            }else{
                System.out.println("Tạo giảng viên thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo giảng viên:")){
                return;
            }
        }
    }

    private void findAllLecturer() {
        List<String[]> rows = new ArrayList<>();
        for (LecturerDTO lecturerDTO : lecturerController.findAll(currentUser.getRole())) {
            rows.add(new String[]{lecturerDTO.getId(), lecturerDTO.getFullName(), lecturerDTO.getDOB().format(Validate.DATE_FORMAT),
                    lecturerDTO.getGender().toString(), lecturerDTO.getEmail(), lecturerDTO.getPhoneNumber(),
                    lecturerDTO.getFacultyName(), lecturerDTO.getStatus().toString()});
        }
        TablePrinter.print(new String[]{"Mã giảng viên", "Tên giảng viên", "Ngày sinh", "Giới tính", "Email", "Số điện thoại",
                "Khoa", "Trạng thái"}, rows);
    }

    private void manageStudent() {
        while(true){
            printCrudMenu("sinh viên");
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllStudent();
                    break;
                case 2:
                    createStudent();
                    break;
                case 3:
                    updateStudent();
                    break;
                case 4:
                    deleteStudent();
                    break;
            }
        }
    }

    private void deleteStudent() {
        while(true){
            String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
            //hiện số bản ghi đăng ký sẽ bị xóa rồi mới hỏi xác nhận
            int registrationCount = studentController.countRegistrationsToDelete(studentID, currentUser.getRole());
            if (registrationCount < 0){
                System.out.println("Không tìm thấy sinh viên");
            }else{
                System.out.println("Sẽ xóa " + registrationCount
                        + " bản ghi đăng ký chưa có điểm của học kì đang mở hoặc đang học");
                if (InputHelper.confirm("Bạn muốn xóa sinh viên có ID: " + studentID)){
                    int status = studentController.deleteStudent(studentID, currentUser.getRole());
                    PrintStatus.printStatusDelete(status, "sinh viên");
                }else{
                    System.out.println("Đã hủy xóa");
                }
            }

            if(!InputHelper.confirm("Tiếp tục xóa sinh viên:")){
                return;
            }
        }
    }

    private void updateStudent() {
        while(true){
            String studentID = InputHelper.readRequired("Nhập ID sinh viên: ");
            StudentDTO studentDTO = studentController.findByID(studentID, currentUser.getRole());
            if (Objects.isNull(studentDTO)){
                System.out.println("Không tìm thấy ID sinh viên");
            }else{
                studentDTO.setFullName(InputHelper.readOptional("Nhập tên sinh viên ", studentDTO.getFullName()));
                studentDTO.setDOB(InputHelper.readBirthDate("Nhập ngày sinh (dd/MM/yyyy): "));
                studentDTO.setGender(InputHelper.readGender());
                studentDTO.setEmail(InputHelper.readOptional("Nhập email ", studentDTO.getEmail()));
                studentDTO.setPhoneNumber(InputHelper.readOptional("Nhập số điện thoại ", studentDTO.getPhoneNumber()));
                studentDTO.setLopSinhHoatName(InputHelper.readOptional("Nhập lớp sinh hoạt ", studentDTO.getLopSinhHoatName()));
                if (studentController.updateStudent(studentDTO, currentUser.getRole())){
                    System.out.println("Cập nhật sinh viên thành công");
                }else{
                    System.out.println("Cập nhật sinh viên thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục cập nhật sinh viên:")){
                return;
            }
        }
    }

    private void createStudent() {
        while(true){

            StudentDTO studentDTO = new StudentDTO();
            studentDTO.setId(InputHelper.readRequired("Nhập ID sinh viên: "));
            studentDTO.setFullName(InputHelper.readRequired("Nhập tên sinh viên: "));
            studentDTO.setDOB(InputHelper.readBirthDate("Nhập ngày sinh (dd/MM/yyyy): "));
            studentDTO.setGender(InputHelper.readGender());
            studentDTO.setEmail(InputHelper.readEmail("Nhập email: "));
            studentDTO.setPhoneNumber(InputHelper.readPhone("Nhập số điện thoại: "));
            studentDTO.setLopSinhHoatName(InputHelper.readRequired("Nhập tên lớp sinh hoạt: "));
            studentDTO.setPersonStatus(PersonStatus.DANG_HOAT_DONG);

            if (studentController.createStudent(studentDTO, currentUser.getRole())){
                System.out.println("Tạo sinh viên thành công");
            }else{
                System.out.println("Tạo sinh viên thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo sinh viên:")){
                return;
            }
        }
    }

    private void findAllStudent() {
        printStudentTable(studentController.findAll(currentUser.getRole()));
    }

    private void printStudentTable(List<StudentDTO> studentDTOS) {
        List<String[]> rows = new ArrayList<>();
        for (StudentDTO studentDTO : studentDTOS) {
            rows.add(new String[]{studentDTO.getId(), studentDTO.getFullName(), studentDTO.getDOB().format(Validate.DATE_FORMAT),
            studentDTO.getGender().toString(), studentDTO.getEmail(), studentDTO.getPhoneNumber(),
            studentDTO.getLopSinhHoatName(), studentDTO.getFacultyName(), studentDTO.getPersonStatus().toString()});
        }
        TablePrinter.print(new String[]{"Mã sinh viên", "Tên sinh viên", "Ngày sinh", "Giới tính", "Email", "Số điện thoại",
                "Lớp sinh hoạt", "Khoa", "Trạng thái"}, rows);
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
                    break;
            }
        }
    }

    private void manageLopSinhHoat() {
        while(true){
            printCrudMenu("lớp sinh hoạt");
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllLopSinhHoat();
                    break;
                case 2:
                    createLopSinhHoat();
                    break;
                case 3:
                    updateLopSinhHoat();
                    break;
                case 4:
                    deleteLopSinhHoat();
                    break;
            }
        }
    }

    private void deleteLopSinhHoat() {
        while(true){
            String lopSinhHoatID = InputHelper.readRequired("Nhập ID lớp sinh hoạt: ");
            int status = lopSinhHoatController.deleteLopSinhHoat(lopSinhHoatID, currentUser.getRole());

            PrintStatus.printStatusDelete(status, "lớp sinh hoạt");

            if(!InputHelper.confirm("Tiếp tục xóa lớp:")){
                return;
            }
        }
    }

    private void updateLopSinhHoat() {
        while(true){
            String lopSinhHoatID = InputHelper.readRequired("Nhập ID lớp sinh hoạt cần cập nhật: ");
            LopSinhHoatDTO lopSinhHoatDTO = lopSinhHoatController.findByLopSinHoatByID(
                    currentUser.getRole() , lopSinhHoatID);

            if (Objects.isNull(lopSinhHoatDTO)){
                System.out.println("Không tìm thấy lớp sinh hoạt");
            }else{
                lopSinhHoatDTO.setName(InputHelper.readOptional("Nhập tên lớp sinh hoạt: ", lopSinhHoatDTO.getName()));
                lopSinhHoatDTO.setFacultyName(InputHelper.readOptional("Nhập tên khoa của lớp: ", lopSinhHoatDTO.getFacultyName()));

                if (lopSinhHoatController.updateLopSinhHoat(lopSinhHoatDTO, currentUser.getRole())){
                    System.out.println("Cập nhật lớp sinh hoạt thành công");
                }else{
                    System.out.println("Cập nhật lớp sinh hoạt thất bại");
                }
            }

            if(!InputHelper.confirm("Tiếp tục cập nhật lớp sinh hoạt:")){
                return;
            }
        }
    }

    private void createLopSinhHoat() {
        while(true){
            LopSinhHoatDTO lopSinhHoatDTO = new LopSinhHoatDTO();
            lopSinhHoatDTO.setId(InputHelper.readRequired("Nhập ID lớp sinh hoạt: "));
            lopSinhHoatDTO.setName(InputHelper.readRequired("Nhập tên lớp sinh hoạt: "));
            lopSinhHoatDTO.setFacultyName(InputHelper.readRequired("Nhập tên khoa của lớp: "));
            if (lopSinhHoatController.createLopSinhHoat(lopSinhHoatDTO, currentUser.getRole())){
                System.out.println("Tạo lớp sinh hoạt thành công");
            }else{
                System.out.println("Tạo lớp sinh hoạt thất bại");
            }

            if(!InputHelper.confirm("Tiếp tục tạo lớp sinh hoạt:")){
                return;
            }
        }
    }

    private void findAllLopSinhHoat() {
        List<String[]> rows = new ArrayList<>();
        for (LopSinhHoatDTO lopSinhHoatDTO : lopSinhHoatController.findAll(currentUser.getRole())) {
            rows.add(new String[]{lopSinhHoatDTO.getId(), lopSinhHoatDTO.getName(), lopSinhHoatDTO.getFacultyName()});
        }
        TablePrinter.print(new String[]{"Mã lớp sinh hoạt", "Tên lớp sinh hoạt", "Khoa"}, rows);
    }

    private void deleteFalcuty() {
        while(true){
            String falcutyID = InputHelper.readRequired("Nhập ID khoa: ");
            int status = facultyController.deleteFalcuty(falcutyID, currentUser.getRole());

            PrintStatus.printStatusDelete(status, "khoa");

            if(!InputHelper.confirm("Tiếp tục xóa khoa:")){
                return;
            }
        }
    }


    private void updateFalcuty() {
        while(true){
            String facultyID = InputHelper.readRequired("Nhập ID khoa: ");
            Faculty updateFaculty = facultyController.findByID(currentUser.getRole() ,facultyID);
            if (Objects.isNull(updateFaculty)){
                System.out.println("Không tìm thấy khoa");
            }else{
                //ko co DTO
                Faculty input = new Faculty(updateFaculty.getId(),
                        InputHelper.readOptional("Nhập tên khoa", updateFaculty.getName()));
                if (facultyController.updateFalcuty(input, currentUser.getRole())){
                    System.out.println("Cập nhật khoa thành công");
                }else{
                    System.out.println("Cập nhật khoa thất bại");
                }
            }
            if(!InputHelper.confirm("Tiếp tục cập nhật khoa:")){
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

            if(!InputHelper.confirm("Tiếp tục tạo khoa:")){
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

    //Cảnh báo khi chuyển DANG_HOC sang DA_KET_THUC mà còn sinh viên thiếu điểm, vẫn cho kết thúc
    private void printMissingScoreWarning(String semesterID) {
        LinkedHashMap<String, Integer> missing = semesterController.findLopHocPhanMissingScore(semesterID,
                currentUser.getRole());
        if (Objects.isNull(missing) || missing.isEmpty()) return;

        System.out.println("Cảnh báo: các lớp học phần còn sinh viên thiếu điểm");
        for (String lopHocPhanID : missing.keySet()) {
            System.out.println("- " + lopHocPhanID + ": " + missing.get(lopHocPhanID) + " sinh viên");
        }
        System.out.println("Vẫn có thể kết thúc học kì, môn thiếu điểm sẽ chưa có điểm tổng kết và không vào GPA");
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
        System.out.println("6. Xem danh sách sinh viên của lớp");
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

    private void printManageAccountMenu() {
        System.out.println("====== QUẢN LÝ TÀI KHOẢN ======");
        System.out.println("1. Xem danh sách tài khoản");
        System.out.println("2. Mở khóa tài khoản");
        System.out.println("3. Đặt lại mật khẩu");
        System.out.println("0. Quay lại");
    }

    //Admin xem danh sách sinh viên của mọi lớp, ở mọi trạng thái học kỳ
    private void findStudentsOfClass() {
        String lopHocPhanID = InputHelper.readRequired("Nhập ID lớp học phần: ");
        List<RegisterCourseDTO> registerCourseDTOS = registerCourseController.findByLopHocPhanID(lopHocPhanID,
                currentUser);
        if (Objects.isNull(registerCourseDTOS)){
            System.out.println("Không tìm thấy lớp học phần");
            return;
        }
        printClassScoreTable(registerCourseDTOS);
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
                System.out.println("Không tìm thấy lớp học phần");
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

    private String gpaToText(BigDecimal gpa) {
        if (Objects.isNull(gpa)) return "Chưa có";
        return gpa.toPlainString();
    }

    //Ô điểm chưa nhập để trống
    private String scoreToText(BigDecimal score) {
        if (Objects.isNull(score)) return "";
        return score.toPlainString();
    }

    private void manageSearch() {
        while(true){
            printSearchMenu();
            int choice = InputHelper.readMenuChoice(0,4);
            switch (choice){
                case 0:
                    return;
                case 1:
                    searchStudent();
                    break;
                case 2:
                    findStudentByLopSinhHoat();
                    break;
                case 3:
                    findStudentByFaculty();
                    break;
                case 4:
                    findLopHocPhanBySemester();
                    break;
            }
        }
    }

    //Tìm theo mã hoặc một phần họ tên, không phân biệt hoa thường
    private void searchStudent() {
        String keyword = InputHelper.readRequired("Nhập mã hoặc một phần họ tên: ");
        List<StudentDTO> studentDTOS = studentController.search(keyword, currentUser.getRole());
        if (Objects.isNull(studentDTOS) || studentDTOS.isEmpty()){
            System.out.println("Không tìm thấy sinh viên nào");
            return;
        }
        printStudentTable(studentDTOS);
    }

    private void findStudentByLopSinhHoat() {
        String lopSinhHoatName = InputHelper.readRequired("Nhập tên lớp sinh hoạt: ");
        List<StudentDTO> studentDTOS = studentController.findByLopSinhHoatName(lopSinhHoatName,
                currentUser.getRole());
        if (Objects.isNull(studentDTOS)){
            System.out.println("Không tìm thấy lớp sinh hoạt");
            return;
        }
        printStudentTable(studentDTOS);
    }

    private void findStudentByFaculty() {
        String facultyName = InputHelper.readRequired("Nhập tên khoa: ");
        List<StudentDTO> studentDTOS = studentController.findByFacultyName(facultyName, currentUser.getRole());
        if (Objects.isNull(studentDTOS)){
            System.out.println("Không tìm thấy khoa");
            return;
        }
        printStudentTable(studentDTOS);
    }


    private void manageAccount() {
        while(true){
            printManageAccountMenu();
            int choice = InputHelper.readMenuChoice(0,3);
            switch (choice){
                case 0:
                    return;
                case 1:
                    findAllAccount();
                    break;
                case 2:
                    unlockAccount();
                    break;
                case 3:
                    resetPassword();
                    break;
            }
        }
    }

    private void findAllAccount() {
        List<String[]> rows = new ArrayList<>();
        for (AccountDTO accountDTO : accountController.findAll(currentUser.getRole())) {
            rows.add(new String[]{accountDTO.getName(), accountDTO.getRole().toString(),
                    accountDTO.getStatus().toString(), String.valueOf(accountDTO.getFailedLoginAttempts())});
        }
        TablePrinter.print(new String[]{"Tên đăng nhập", "Vai trò", "Trạng thái", "Số lần sai"}, rows);
    }

    private void unlockAccount() {
        while (true) {
            String userName = InputHelper.readRequired("Nhập tên đăng nhập: ");
            if (InputHelper.confirm("Mở khóa tài khoản " + userName)) {
                PrintStatus.printStatusUnlock(accountController.unlock(userName, currentUser.getRole()));
            } else {
                System.out.println("Đã hủy thao tác");
            }
            if (!InputHelper.confirm("Tiếp tục mở khóa:")) {
                return;
            }
        }
    }

    private void resetPassword() {
        while (true) {
            String userName = InputHelper.readRequired("Nhập tên đăng nhập: ");
            if (InputHelper.confirm("Đặt lại mật khẩu của " + userName + " về mặc định (trùng tên đăng nhập)")) {
                if (accountController.resetPassword(userName, currentUser.getRole())) {
                    System.out.println("Đặt lại mật khẩu thành công");
                } else {
                    System.out.println("Không tìm thấy tài khoản");
                }
            } else {
                System.out.println("Đã hủy thao tác");
            }
            if (!InputHelper.confirm("Tiếp tục đặt lại mật khẩu:")) {
                return;
            }
        }
    }
}
