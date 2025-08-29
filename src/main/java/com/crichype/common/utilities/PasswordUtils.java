package com.crichype.common.utilities;

import com.crichype.common.constants.Constants;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PasswordUtils {

    private static final int GCM_TAG_LENGTH = 128;
    private static final int GCM_IV_LENGTH = 96;

    //To get the secret key
    public static String getKey() {
        Map<String, String> envVariables = new HashMap<>();
        try (Stream<String> lines = Files.lines(Path.of(".env"))) {
            lines.forEach(line -> {
                String[] parts = line.split("=", 2);
                if (parts.length == 2) {
                    String key = parts[0];
                    String value = parts[1];
                    envVariables.put(key, value);
                }
            });
        } catch (IOException exception) {
            log.error("Error while getting the key:" + exception);
        }
        return envVariables.get("SECRET_KEY");

    }

    //To encrypt the password
    public static String encrypt(String plainText) throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidKeyException, InvalidAlgorithmParameterException,
            IllegalBlockSizeException, BadPaddingException {
        SecretKeySpec secretKey = new SecretKeySpec(Base64.getDecoder().decode(getKey().getBytes()), Constants.AES_METHOD);
        Cipher cipher = Cipher.getInstance(Constants.AES_GCM_NOPADDING);
        byte[] iv = new byte[GCM_IV_LENGTH];
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmParameterSpec);
        byte[] cipherText = cipher.doFinal(plainText.getBytes());
        return Constants.ENC + Base64.getEncoder().encodeToString(cipherText) + Constants.CLOSE_BRACKET;
    }

    //To Decrypt the password
    public static String decrypt(String encryptedText) throws NoSuchAlgorithmException, NoSuchPaddingException,
            InvalidKeyException, InvalidAlgorithmParameterException,
            IllegalBlockSizeException, BadPaddingException {
        if (!isEncryptedText(encryptedText)) {
            return encryptedText;
        }
        String encodedCipherText = extractEncodedCipherText(encryptedText);
        SecretKeySpec secretKey = createSecretKey();
        Cipher cipher = createCipher(secretKey);
        byte[] plainText = decryptCipherText(cipher, encodedCipherText);
        return new String(plainText);
    }

    private static boolean isEncryptedText(String text) {
        return text.startsWith(Constants.ENC) && text.endsWith(Constants.CLOSE_BRACKET);
    }

    private static String extractEncodedCipherText(String encryptedText) {
        return encryptedText.substring(4, encryptedText.length() - 1); // Remove "ENC(" and ")"
    }

    private static SecretKeySpec createSecretKey() {
        return new SecretKeySpec(Base64.getDecoder().decode(getKey().getBytes()), Constants.AES_METHOD);
    }

    private static Cipher createCipher(SecretKeySpec secretKey)
            throws NoSuchAlgorithmException, NoSuchPaddingException, InvalidKeyException,
            InvalidAlgorithmParameterException {
        Cipher cipher = Cipher.getInstance(Constants.AES_GCM_NOPADDING);
        byte[] iv = new byte[GCM_IV_LENGTH];
        GCMParameterSpec gcmParameterSpec = new GCMParameterSpec(GCM_TAG_LENGTH, iv);
        cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmParameterSpec);
        return cipher;
    }

    private static byte[] decryptCipherText(Cipher cipher, String encodedCipherText)
            throws IllegalBlockSizeException, BadPaddingException {
        return cipher.doFinal(Base64.getDecoder().decode(encodedCipherText));
    }

}