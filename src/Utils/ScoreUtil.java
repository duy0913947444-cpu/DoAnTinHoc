package Utils;

import Entity.RegisterCourse;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class ScoreUtil {
    private static final BigDecimal DIEM_DAT = new BigDecimal("4.5");

    //Điểm tổng kết thang 10, làm tròn half up 1 chữ số; chưa đủ 3 cột thì trả null
    public static BigDecimal tongKet(RegisterCourse registerCourse) {
        if (Objects.isNull(registerCourse.getDiemChuyenCan()) || Objects.isNull(registerCourse.getDiemGiuaKy())
                || Objects.isNull(registerCourse.getDiemCuoiKy())) return null;

        BigDecimal tongKet = registerCourse.getDiemChuyenCan().multiply(new BigDecimal("0.1"))
                .add(registerCourse.getDiemGiuaKy().multiply(new BigDecimal("0.3")))
                .add(registerCourse.getDiemCuoiKy().multiply(new BigDecimal("0.6")));
        return tongKet.setScale(1, RoundingMode.HALF_UP);
    }

    //Điểm thang 4 = tổng kết đã làm tròn × 4 / 10
    public static BigDecimal thang4(BigDecimal tongKet) {
        if (Objects.isNull(tongKet)) return null;
        return tongKet.multiply(new BigDecimal("4")).divide(BigDecimal.TEN, 2, RoundingMode.HALF_UP);
    }

    public static boolean isDat(BigDecimal tongKet) {
        return Objects.nonNull(tongKet) && tongKet.compareTo(DIEM_DAT) >= 0;
    }
    public static String gpaToText(BigDecimal gpa) {
        if (Objects.isNull(gpa)) return "Chưa có";
        return gpa.toPlainString();
    }

    public static String ketQua(BigDecimal tongKet) {
        if (Objects.isNull(tongKet)) return "Chưa có điểm";
        return isDat(tongKet) ? "Đạt" : "Rớt";
    }

    //GPA = tổng (thang 4 × tín chỉ) / tổng tín chỉ, làm tròn 2 chữ số; không có tín chỉ thì trả null
    public static BigDecimal gpa(BigDecimal tongDiemNhanTinChi, int tongTinChi) {
        if (tongTinChi == 0) return null;
        return tongDiemNhanTinChi.divide(new BigDecimal(tongTinChi), 2, RoundingMode.HALF_UP);
    }

    //Xếp loại theo GPA đã làm tròn 2 chữ số
    public static String xepLoai(BigDecimal gpa) {
        if (Objects.isNull(gpa)) return "Chưa có";
        if (gpa.compareTo(new BigDecimal("3.60")) >= 0) return "Xuất sắc";
        if (gpa.compareTo(new BigDecimal("3.20")) >= 0) return "Giỏi";
        if (gpa.compareTo(new BigDecimal("2.50")) >= 0) return "Khá";
        if (gpa.compareTo(new BigDecimal("2.00")) >= 0) return "Trung bình";
        if (gpa.compareTo(new BigDecimal("1.00")) >= 0) return "Yếu";
        return "Kém";
    }
}
