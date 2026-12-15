package UI;

public class PrintStatus {

    public static void printStatusDelete(int status, String entity) {
        switch (status){
            case 0:
                System.out.println("Bạn không có quyền trong " + entity);
                break;
            case 1:
                System.out.println("Không tìm thấy " + entity);
                break;
            case 2:
                System.out.println(entity + " còn quan hệ không xóa được");
                break;
            case 3:
                System.out.println("Thành công");
                break;
            case 4:
                System.out.println("Xóa thất bại");
                break;
        }
    }
    public static void printStatusChangeSemesterStatus(int changeStatus){
        switch (changeStatus) {
            case 0:
                System.out.println("Bạn không có quyền");
                break;
            case 2:
                System.out.println("Học kì đã kết thúc, không chuyển tiếp được");
                break;
            case 3:
                System.out.println("Đang có học kì khác ở MO_DANG_KY");
                break;
            case 4:
                System.out.println("Chuyển trạng thái thành công");
                break;
            case 5:
                System.out.println("Không có 2 học kì trùng trạng thái");
                break;
            default:
                System.out.println("Không tìm thấy học kì");
        }
    }

    public static void printStatusRegister(int registerStatus){
        switch (registerStatus) {
            case 0:
                System.out.println("Bạn không có quyền");
                break;
            case 1:
                System.out.println("Không tìm thấy sinh viên hoặc sinh viên đã bị xóa");
                break;
            case 2:
                System.out.println("Không tìm thấy lớp học phần");
                break;
            case 3:
                System.out.println("Học kì của lớp không mở đăng ký");
                break;
            case 4:
                System.out.println("Lớp đã đủ sĩ số");
                break;
            case 5:
                System.out.println("Đã đăng ký lớp này rồi");
                break;
            case 6:
                System.out.println("Đã đăng ký lớp khác cùng môn trong học kì");
                break;
            case 7:
                System.out.println("Môn không thuộc khoa của sinh viên và không dùng chung");
                break;
            case 8:
                System.out.println("Vượt quá 24 tín chỉ trong học kì");
                break;
            case 9:
                System.out.println("Đăng ký thành công");
                break;
            default:
                System.out.println("Đăng ký thất bại");
        }
    }

    public static void printStatusCancel(int cancelStatus){
        switch (cancelStatus) {
            case 0:
                System.out.println("Bạn không có quyền");
                break;
            case 1:
                System.out.println("Không tìm thấy bản ghi đăng ký");
                break;
            case 2:
                System.out.println("Học kì không còn mở đăng ký");
                break;
            case 3:
                System.out.println("Đã có điểm, không hủy được");
                break;
            case 4:
                System.out.println("Hủy đăng ký thành công");
                break;
            default:
                System.out.println("Hủy đăng ký thất bại");
        }
    }

    public static void printStatusUpdateScore(int updateStatus){
        switch (updateStatus) {
            case 0:
                System.out.println("Bạn không có quyền");
                break;
            case 1:
                System.out.println("Không tìm thấy bản ghi đăng ký");
                break;
            case 2:
                System.out.println("Bạn không dạy lớp học phần này");
                break;
            case 3:
                System.out.println("Học kì không ở trạng thái cho phép nhập điểm");
                break;
            case 4:
                System.out.println("Sinh viên đã bị xóa");
                break;
            case 5:
                System.out.println("Điểm phải từ 0 đến 10");
                break;
            case 6:
                System.out.println("Lưu điểm thành công");
                break;
            default:
                System.out.println("Lưu điểm thất bại");
        }
    }

    public static void printStatusUnlock(int unlockStatus){
        switch (unlockStatus) {
            case 0:
                System.out.println("Bạn không có quyền");
                break;
            case 1:
                System.out.println("Không tìm thấy tài khoản");
                break;
            case 2:
                System.out.println("Sinh viên, giảng viên đã bị xóa, không mở khóa được");
                break;
            case 3:
                System.out.println("Mở khóa thành công");
                break;
            default:
                System.out.println("Mở khóa thất bại");
        }
    }
}
