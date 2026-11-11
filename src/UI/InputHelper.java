package UI;

import Enums.Gender;
import Enums.PersonStatus;
import Utils.Validate;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.Scanner;

public class InputHelper {

//    int choice = InputHelper.readMenuChoice(0, 4);
//    String tenKhoa = InputHelper.readRequired("Tên khoa: ");
//    int soTinChi = InputHelper.readInt("Số tín chỉ: ", 1, 6);
//    LocalDate ngaySinh = InputHelper.readBirthDate("Ngày sinh (dd/MM/yyyy): ");

    private static final Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

    // Root
    public static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().strip();
    }

    public static int readMenuChoice(int min, int max) {
        return readInt("Chọn: ", min, max);
    }

    // Bắt buộc nhập, không rỗng, không có dấu phẩy
    public static String readRequired(String prompt) {
        while (true) {
            String value = readLine(prompt);
            if (Validate.isNullOrEmpty(value)) {
                System.out.println("Không được để trống.");
            } else if (Validate.hasComma(value)) {
                System.out.println("Không được nhập dấu phẩy.");
            } else {
                return value;
            }
        }
    }

    public static int readInt(String prompt, int min, int max) {
        while (true) {
            String value = readLine(prompt);

            try{
                int number = Integer.parseInt(value);
                if (number >= min && number <= max)
                    return number;
            }catch (NumberFormatException e){
                System.out.println(e.getMessage());
            }

            System.out.println("Vui lòng nhập số từ " + min + " đến " + max + ".");
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            LocalDate date = Validate.parseDate(readLine(prompt));
            if (date != null) {
                return date;
            }
            System.out.println("Ngày phải đúng dạng dd/MM/yyyy và là ngày có thật.");
        }
    }


    public static LocalDate readBirthDate(String prompt) {
        while (true) {
            LocalDate date = readDate(prompt);
            if (!date.isAfter(LocalDate.now())) {
                return date;
            }
            System.out.println("Ngày sinh không được ở tương lai.");
        }
    }

    public static BigDecimal readScore(String prompt) {
        while (true) {
            BigDecimal score = Validate.parseScore(readLine(prompt));
            if (score != null) {
                return score;
            }
            System.out.println("Điểm phải là số từ 0 đến 10, dùng dấu chấm, ví dụ 7.5.");
        }
    }

    public static String readEmail(String prompt) {
        while (true) {
            String email = readRequired(prompt);
            if (Validate.isEmail(email)) {
                return email;
            }
            System.out.println("Email phải có đúng một @ và có tên miền, ví dụ ten@truong.edu.vn.");
        }
    }

    public static String readPhone(String prompt) {
        while (true) {
            String phone = readRequired(prompt);
            if (Validate.isPhone(phone)) {
                return phone;
            }
            System.out.println("Số điện thoại phải gồm 10 chữ số và bắt đầu bằng 0.");
        }
    }

    public static Gender readGender() {
        int choice = readInt("Giới tính (1. Nam, 2. Nữ): ", 1, 2);
        return choice == 1 ? Gender.NAM : Gender.NU;
    }
    public static PersonStatus readPersonStatus() {
        int choice = readInt("Trạng thái (1. Hoạt động, 2. Đã xóa): ", 1, 2);
        return choice == 1 ? PersonStatus.DANG_HOAT_DONG : PersonStatus.DA_XOA;
    }

    // Hỏi trước khi xóa
    public static boolean confirm(String prompt) {
        while (true) {
            String value = readLine(prompt + " (Y/N): ");
            if ("Y".equalsIgnoreCase(value)) {
                return true;
            }
            if ("N".equalsIgnoreCase(value)) {
                return false;
            }
            System.out.println("Vui lòng nhập Y hoặc N.");
        }
    }

    // Dùng khi sửa: hiện giá trị cũ, Enter thì giữ nguyên
    public static String readOptional(String prompt, String currentValue) {
        while (true) {
            String value = readLine(prompt + " [" + currentValue + "] (enter để giữ): ");
            if (value.isEmpty()) {
                return currentValue;
            }
            if (!Validate.hasComma(value)) {
                return value;
            }
            System.out.println("Không được nhập dấu phẩy.");
        }
    }

    // Dùng khi nhập điểm: Enter giữ điểm cũ, dấu - để xóa về chưa nhập
    public static BigDecimal readScoreOrKeep(String prompt, BigDecimal currentScore) {
        String shown = currentScore == null ? "trống" : currentScore.toPlainString();
        while (true) {
            String value = readLine(prompt + " [" + shown + "]: ");
            if (value.isEmpty()) {
                return currentScore;
            }
            if (value.equals("-")) {
                return null;
            }
            BigDecimal score = Validate.parseScore(value);
            if (score != null) {
                return score;
            }
            System.out.println("Điểm phải là số từ 0 đến 10, dùng dấu chấm, ví dụ 7.5.");
        }
    }
}