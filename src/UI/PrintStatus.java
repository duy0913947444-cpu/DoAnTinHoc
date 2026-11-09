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
}
