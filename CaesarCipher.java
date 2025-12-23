

public class CaesarCipher implements Cipher {
    @Override
    public String getName() {
        return "Caesar Cipher";
    }
    private char shiftChar(char c, int shift){
        if(c>= 'A' && c<= 'Z'){
            return (char) (((c-'A' + shift) % 26) + 'A');

        }
        return c;
    }
    private int getShift(String key) throws NumberFormatException{
        int shift = Integer.parseInt(key.trim());
        return shift % 26;
    }
    @Override
    public String encrypt(String message, String key){
        try{
            int shift = getShift(key);
            StringBuilder ciphertext = new StringBuilder();
            String normalizedMessage = message.toUpperCase();

            for (char c : normalizedMessage.toCharArray()){
                ciphertext.append(shiftChar(c, shift));
            }
            return ciphertext.toString();
        }catch(NumberFormatException e){
            return "ERROR: Caesar cipher key must be an integer.";
        }
    }
    @Override
    public String decrypt(String ciphertext, String key){
        try{
            int shift = getShift(key);
            StringBuilder plaintext  = new StringBuilder();
            String normalizedCipertext = ciphertext.toUpperCase();

            for(char c : normalizedCipertext.toCharArray()){
                plaintext.append(shiftChar(c, 26- shift));
            }
            return plaintext.toString();
        }catch(NumberFormatException e){
            return "ERROR: Caesar cipher key must be an integer.";
        }
    }

} 
