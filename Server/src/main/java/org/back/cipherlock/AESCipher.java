package org.back.cipherlock;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;

import static org.back.Main.ANSI_RED;
import static org.back.Main.ANSI_RESET;

public class AESCipher {
    private static SecretKey secretKey;

    public AESCipher() {
    }

    public static void setKey(String strKey) {
//        Decode raw String into Base64 again and change it to Secret key Spec
        byte[] keyBytes = Base64.getDecoder().decode(strKey);
        secretKey = new SecretKeySpec(keyBytes, 0, keyBytes.length, "AES");
    }

    public String encrypt(String input) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encryptedBytes = cipher.doFinal(input.getBytes());

            // Encode dữ liệu đã mã hóa thành chuỗi Base64
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public String decrypt(String input) {
        try {
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.DECRYPT_MODE, secretKey);

            // Decode chuỗi Base64 để có mảng byte
            byte[] encryptedBytes = Base64.getDecoder().decode(input);

            // Giải mã dữ liệu
            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);

            // Chuyển mảng byte giải mã thành chuỗi
            return new String(decryptedBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
