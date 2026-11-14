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
            case 0: System.out.println("Bạn không có quyền"); break;
            case 2: System.out.println("Học kì đã kết thúc, không chuyển tiếp được"); break;
            case 3: System.out.println("Đang có học kì khác ở MO_DANG_KY"); break;
            case 4: System.out.println("Chuyển trạng thái thành công"); break;
            default: System.out.println("Không tìm thấy học kì");
        }
    }
}
