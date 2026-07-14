package com.ticket.ticketingsystem.service.security;

import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class CryptoUtility {

    public String decrypt(String cipherText, String integrationKey, String merchantCode) {
        try {
            byte[] key = adjustLength(decode(integrationKey), 32);

            byte[] iv = adjustLength(decode(merchantCode), 32);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

            cipher.init(
                    Cipher.DECRYPT_MODE,
                    new SecretKeySpec(key, "AES"),
                    new IvParameterSpec(iv)
                    );

            byte[] decrypted = cipher.doFinal(Base64.getDecoder().decode(cipherText));
            return new String(decrypted, StandardCharsets.UTF_8);
        }
        catch (Exception ex) {
            throw new IllegalStateException(
                    "Unable to decrypt webhook hash",
                    ex
            );
        }
    }

    private byte[] decode(String cipherText) {
        try {
            return Base64.getDecoder().decode(cipherText);
        }
        catch (IllegalArgumentException e) {
            return cipherText.getBytes(StandardCharsets.UTF_8);
        }
    }

    private byte[] adjustLength(byte[] bytes, int requiredLength) {
        byte[] result = new byte[requiredLength];
        System.arraycopy(bytes, 0, result, 0, Math.min(bytes.length, requiredLength));
        return result;
    }
}
