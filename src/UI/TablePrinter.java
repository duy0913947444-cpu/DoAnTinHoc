package UI;

import java.util.List;

public class TablePrinter {

    public static void print(String[] headers, List<String[]> rows) {
        if (rows.isEmpty()) {
            System.out.println("(Không có dữ liệu)");
            return;
        }
        int[] widths = columnWidths(headers, rows);
        String border = border(widths);

        System.out.println(border);
        System.out.println(row(headers, widths));
        System.out.println(border);
        for (String[] r : rows) {
            System.out.println(row(r, widths));
        }
        System.out.println(border);
        System.out.println("Tổng: " + rows.size() + " dòng");
    }

    // Độ rộng mỗi cột = ô dài nhất của cột đó
    private static int[] columnWidths(String[] headers, List<String[]> rows) {
        int[] widths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            widths[i] = headers[i].length();
        }
        for (String[] r : rows) {
            for (int i = 0; i < r.length; i++) {
                widths[i] = Math.max(widths[i], text(r[i]).length());
            }
        }
        return widths;
    }

    // Đường kẻ: +------+-----------+
    private static String border(int[] widths) {
        StringBuilder sb = new StringBuilder("+");
        for (int w : widths) {
            sb.append("-".repeat(w + 2)).append("+");
        }
        return sb.toString();
    }

    // Một dòng: | CNTT | Công nghệ |
    private static String row(String[] cells, int[] widths) {
        StringBuilder sb = new StringBuilder("|");
        for (int i = 0; i < widths.length; i++) {
            sb.append(" ").append(padRight(text(cells[i]), widths[i])).append(" |");
        }
        return sb.toString();
    }

    private static String padRight(String s, int width) {
        return s + " ".repeat(width - s.length());
    }

    // Ô chưa có giá trị thì in rỗng
    private static String text(String s) {
        return s == null ? "" : s;
    }
}