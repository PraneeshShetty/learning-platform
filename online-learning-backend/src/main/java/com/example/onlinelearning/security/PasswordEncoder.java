package com.example.onlinelearning.security;

import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class PasswordEncoder {

    public static String encode(String password) {
        try {
            // Generate a random salt
            SecureRandom random = new SecureRandom();
            byte[] salt = new byte[16];
            random.nextBytes(salt);

            // Hash the password with salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(password.getBytes());

            // Combine salt and hashed password
            byte[] saltAndPassword = new byte[salt.length + hashedPassword.length];
            System.arraycopy(salt, 0, saltAndPassword, 0, salt.length);
            System.arraycopy(hashedPassword, 0, saltAndPassword, salt.length, hashedPassword.length);

            // Return base64 encoded result
            return Base64.getEncoder().encodeToString(saltAndPassword);
        } catch (Exception e) {
            throw new RuntimeException("Error encoding password", e);
        }
    }

    public static boolean matches(String rawPassword, String encodedPassword) {
        try {
            // Decode the stored password
            byte[] saltAndPassword = Base64.getDecoder().decode(encodedPassword);

            // Extract salt
            byte[] salt = new byte[16];
            System.arraycopy(saltAndPassword, 0, salt, 0, 16);

            // Hash the provided password with the same salt
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            md.update(salt);
            byte[] hashedPassword = md.digest(rawPassword.getBytes());

            // Compare the hashes
            for (int i = 0; i < hashedPassword.length; i++) {
                if (saltAndPassword[16 + i] != hashedPassword[i]) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            throw new RuntimeException("Error matching password", e);
        }
    }
}
