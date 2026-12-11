package br.com.sistema.security;
import java.security.*;
import java.util.*;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public final class PasswordHash {
    private static final int ITERATIONS = 600000;
    private static final String PREFIX = "pbkdf2-sha256$";
    private PasswordHash() {}
    public static boolean isHash(String value) { return value != null && value.startsWith(PREFIX); }
    public static String hash(String password) {
        if (password == null || password.isEmpty()) throw new IllegalArgumentException("Senha obrigatoria");
        byte[] salt = new byte[16]; new SecureRandom().nextBytes(salt);
        return PREFIX + ITERATIONS + "$" + Base64.getEncoder().encodeToString(salt) + "$" + Base64.getEncoder().encodeToString(derive(password,salt,ITERATIONS));
    }
    public static boolean verify(String password, String stored) {
        if (password == null || password.isEmpty() || !isHash(stored)) return false;
        try {
            String[] parts = stored.split("\\$", -1);
            if (parts.length != 4) return false;
            int rounds = Integer.parseInt(parts[1]);
            if (rounds < ITERATIONS || rounds > 2000000) return false;
            byte[] salt = Base64.getDecoder().decode(parts[2]), expected = Base64.getDecoder().decode(parts[3]);
            return salt.length == 16 && expected.length == 32 && MessageDigest.isEqual(expected,derive(password,salt,rounds));
        } catch (IllegalArgumentException ex) { return false; }
    }
    private static byte[] derive(String password, byte[] salt, int rounds) {
        char[] chars = password.toCharArray();
        PBEKeySpec spec = new PBEKeySpec(chars,salt,rounds,256);
        try { return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded(); }
        catch (GeneralSecurityException ex) { throw new IllegalStateException("PBKDF2 indisponivel",ex); }
        finally { spec.clearPassword(); Arrays.fill(chars,'\0'); }
    }
}
