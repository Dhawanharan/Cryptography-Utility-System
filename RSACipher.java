import java.math.BigInteger;
import java.nio.charset.StandardCharsets;

public class RSACipher implements Cipher {
    @Override
    public String getName(){
        return "RSA (Asymmetric) Cipher";
    }
    @Override
    public String encrypt(String message, String key){
        try{
            String[] parts = key.split(",");
            BigInteger e = new BigInteger(parts[0].trim());
            BigInteger n = new BigInteger(parts[1].trim());

            byte[] bytes = message.getBytes(StandardCharsets.UTF_8);
            BigInteger m = new BigInteger(1, bytes);

            if(m.compareTo(n) >= 0){
                return "ERROR: Message is too long for this modulus (n)";
            }
            BigInteger c = m.modPow(e, n);
            return c.toString();
        }catch(Exception e){
            return "ERROR: RSA key must be in format 'e,n' (eg. 65537, 3233)";
        }
    }
    @Override
    public String decrypt(String ciphertext, String key){
        try{
            String[] parts = key.split(",");
            BigInteger d = new BigInteger(parts[0].trim());
            BigInteger n = new BigInteger(parts[1].trim());

            BigInteger c = new BigInteger(ciphertext.trim());
            BigInteger m = c.modPow(d, n);

            return new String(m.toByteArray(), StandardCharsets.UTF_8);
        }catch(Exception e){
            return "ERROR: RSA key must be in format 'd,n'";
        }
    }
}
