package org.karthiworks.kdf;

import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;

public class KeyDerivationFunction {

    public static void main(String[] args) throws NoSuchAlgorithmException, InvalidKeySpecException {

        //password provided by user
        char[] password = "hel1234".toCharArray();
        // Generate a random salt for extra security
        byte[] salt = new byte[256];
        new SecureRandom().nextBytes(salt);

        // PBKDF2 parameters: password, salt, iterations, key length
        PBEKeySpec spec = new PBEKeySpec(password, salt, 65536, 256);
        // create the key factory and generate the derived key
        SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
        SecretKey derivedKey = factory.generateSecret(spec);

        // show results
        System.out.println("Derived key (hex): " + bytesToHex(derivedKey.getEncoded()));
        System.out.println("Salt used (hex): " + bytesToHex(salt));

    }

    // Helper method to convert bytes to hex string
    private static String bytesToHex(byte[] bytes) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bytes) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

}
