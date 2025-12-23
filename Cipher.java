

public interface Cipher{
    String encrypt(String message, String key);
    String decrypt(String ciphertext, String key);
    String getName();
}