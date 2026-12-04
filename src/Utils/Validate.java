package Utils;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.Objects;

public class Validate {
    // STRICT để từ chối ngày không có thật như 31/02/2005
    public static final DateTimeFormatter DATE_FORMAT =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);

    public static boolean isNullOrEmpty(String s){
        return Objects.isNull(s) || s.isEmpty() || s.isBlank();
    }

    // validate ngày sinh: phải có giá trị và không ở tương lai
    public static boolean isValidBirthDate(LocalDate date) {
        return Objects.nonNull(date) && !date.isAfter(LocalDate.now());
    }

    public static boolean isNumberNuLL(Integer integer){
        return Objects.isNull(integer);
    }

    public static boolean hasComma(String s) {
        return s.contains(",");
    }

    public static boolean isSoTinChi(Integer soTinChi){
        if (Objects.isNull(soTinChi)) return false;
        if (soTinChi < 1 || soTinChi > 6) return false;
        return true;
    }

    public static boolean isDungChung(Integer soTinChi){
        if (Objects.isNull(soTinChi)) return false;
        if (soTinChi < 0 || soTinChi > 1) return false;
        return true;
    }

    // validate email
    public static boolean isEmail(String s) {
        return s.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    }

    // validate phoneNumber
    public static boolean isPhone(String s) {
        return s.matches("0\\d{9}");
    }

    // validate Date
    public static LocalDate parseDate(String s) {
        try {
            return LocalDate.parse(s, DATE_FORMAT);
        } catch (DateTimeParseException e) {
            return null;
        }
    }

    //Mã học kỳ dạng năm-kỳ: 4 chữ số năm, kỳ 1, 2 (chính) hoặc 3 (hè), ví dụ 2026-1
    public static boolean isSemesterID(String s) {
        return Objects.nonNull(s) && s.matches("\\d{4}-[123]");
    }

    // validate Score
    public static BigDecimal parseScore(String s) {
        if (!s.matches("\\d+(\\.\\d+)?")) {
            return null;
        }
        BigDecimal score = new BigDecimal(s);
        return score.compareTo(BigDecimal.TEN) > 0 ? null : score;
    }
}