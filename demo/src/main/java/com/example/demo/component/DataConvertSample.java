package com.example.demo.component;

import org.springframework.stereotype.Component;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

@Component
public class DataConvertSample {

    /**
     * データコンバート
     * 
     * @param data
     * @return
     */
    public String convert(String data) {
        // SHA-256
        try {
            MessageDigest sha256 = MessageDigest.getInstance("SHA-256");
            byte[] sha256Byte = sha256.digest("Hello World".getBytes());

            // Java17以降からしか使用出来ない
            HexFormat hex = HexFormat.of().withLowerCase();
            String hexString = hex.formatHex(sha256Byte);
            System.out.println("SHA256");
            System.out.println(hexString);
            return hexString;
        } catch (NoSuchAlgorithmException e) {

        }
        return data;
    }

}
