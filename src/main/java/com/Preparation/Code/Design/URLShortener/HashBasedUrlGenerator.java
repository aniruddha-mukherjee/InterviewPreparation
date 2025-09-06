package com.Preparation.Code.Design.URLShortener;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;

public class HashBasedUrlGenerator implements IUrlGenerator{

    @Override
    public String generate(String originalUrl) throws NoSuchAlgorithmException {
        // Append timestamp so same URL generates different codes
        String input = originalUrl + Instant.now().toEpochMilli();
        byte[] hash = sha256(input);

        // Take first few bytes of hash, convert to Base62
        long num = 0;
        for (int i = 0; i < 6; i++) {   // 6 bytes -> enough randomness
            num = (num << 8) | (hash[i] & 0xFF);
        }

        return encodeBase62(num);
    }

    private byte[] sha256(String input) throws NoSuchAlgorithmException {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            return digest.digest(input.getBytes(StandardCharsets.UTF_8));
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }

    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private String encodeBase62(long num) {
        if (num == 0) return "0";
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int remainder = (int) (num % 62);
            sb.append(BASE62.charAt(remainder));
            num /= 62;
        }
        return sb.reverse().toString();
    }
}
