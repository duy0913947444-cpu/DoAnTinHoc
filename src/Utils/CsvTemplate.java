package Utils;

import Entity.Account;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;

public abstract class CsvTemplate<T> {
    protected String path;
    protected String header;
    //Các dòng đã lưu thành công gần nhất, dùng để khôi phục bộ nhớ khi ghi file lỗi
    private List<String[]> lastSavedRows = new ArrayList<>();

    protected CsvTemplate(String path, String header){
        this.path = path;
        this.header = header;
    }

    //Convert String[] to entity
    protected abstract T toObject(String[] cols);

    protected abstract String[] toCols(T entity);

    //Key của dòng trong LinkedHashMap, mặc định là cột đầu; bảng có khóa kép thì override
    protected String keyOf(String[] cols) {
        return cols[0];
    }

    public LinkedHashMap<String, T> readAll() {
        LinkedHashMap<String, T> results = new LinkedHashMap<>();
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(this.path), StandardCharsets.UTF_8))){
            String line;
            br.readLine();
            while(Objects.nonNull(line = br.readLine())){
                if(line.isBlank()) continue;
                String[] cols = line.split(",", -1);
                results.put(keyOf(cols), toObject(cols));
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        rememberSaved(results);
        return results;
    }
    //Ghi ra file tạm rồi đổi tên; lỗi thì khôi phục bộ nhớ về lần lưu trước và báo lỗi
    public void writeAll(LinkedHashMap<String, T> entities){
        File file = new File(this.path);
        File tmp = new File(this.path + ".tmp");
        try {
            try(BufferedWriter bw = new BufferedWriter(
                    new OutputStreamWriter(new FileOutputStream(tmp), StandardCharsets.UTF_8))){
                bw.write(this.header);
                bw.newLine();
                for (T entity : entities.values()){
                    String[] csvLine = toCols(entity);
                    bw.write(String.join(",", csvLine));
                    bw.newLine();
                }
            }
            Files.move(tmp.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException ex) {
            tmp.delete();
            restoreSaved(entities);
            throw new CsvWriteException("Không ghi được file " + this.path
                    + ". Hãy đóng file nếu đang mở (ví dụ bằng Excel) rồi thử lại. Thao tác vừa rồi chưa được lưu.");
        }
        rememberSaved(entities);
    }

    private void rememberSaved(LinkedHashMap<String, T> entities) {
        lastSavedRows = new ArrayList<>();
        for (T entity : entities.values()){
            lastSavedRows.add(toCols(entity));
        }
    }

    private void restoreSaved(LinkedHashMap<String, T> entities) {
        entities.clear();
        for (String[] cols : lastSavedRows){
            entities.put(keyOf(cols), toObject(cols));
        }
    }

}
