package Utils;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

public class GeneratePasswordUtil {

    public static String generateSalt(){
        SecureRandom sr = new SecureRandom();
        byte[] salt = new byte[16];
        sr.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }

    public static String hashPassword(String password, String salt){
        //Bo bam 256
        MessageDigest digest = null;
        try {
            digest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException e) {
            System.out.println(e.getMessage());
            return null;
        }
        String data = password + salt;
        //gen byte theo UTF8
        byte[] input = data.getBytes(StandardCharsets.UTF_8);
        //hash data
        byte[] hash = digest.digest(input);
        //convert byte to hex
        return HexFormat.of().formatHex(hash);
    }
}
