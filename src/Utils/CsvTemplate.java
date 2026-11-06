package Utils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public abstract class CsvTemplate<T> {
    protected String path;
    protected String header;

    protected CsvTemplate(String path, String header){
        this.path = path;
        this.header = header;
    }

    //Convert String[] to entity
    protected abstract T toObject(String[] cols);

    protected abstract String[] toCols(T entity);

    public ArrayList<T> readAll() {
        ArrayList<T> results = new ArrayList<>();
        try(BufferedReader br = new BufferedReader(
                new InputStreamReader(new FileInputStream(this.path), StandardCharsets.UTF_8))){
            String line;
            br.readLine();
            while(Objects.nonNull(line = br.readLine())){
                if(line.isBlank()) continue;
                String[] cols = line.split(",", -1);
                results.add(toObject(cols));
            }
        }catch (IOException e){
            System.out.println(e.getMessage());
        }
        return results;
    }
    public void writeAll(List<T> entities){

        try(BufferedWriter bw = new BufferedWriter(
                new OutputStreamWriter(new FileOutputStream(this.path), StandardCharsets.UTF_8))){
            bw.write(this.header);
            bw.newLine();
            for (T entity : entities){
                String[] csvLine = toCols(entity);
                bw.write(String.join(",", csvLine));
                bw.newLine();
            }
        } catch (FileNotFoundException ex) {
            System.out.println("Can not find file");
        } catch (IOException ex) {
            System.out.println("Write errors " + ex.getMessage());
        }
    }
}
