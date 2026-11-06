package Utils;

import java.util.Objects;

public class Validate {
    public static boolean isNullOrEmpty(String s){
        return Objects.isNull(s) || s.isEmpty() || s.isBlank();
    }
    public static boolean isNumberNuLL(Integer integer){
        return Objects.isNull(integer);
    }
}
