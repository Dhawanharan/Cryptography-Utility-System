public class PolyalphabeticCipher implements Cipher{
    @Override
    public String getName(){
        return "Polyalphabetic (Vigenere) Cipher";
    }
    @Override
    public String encrypt(String message, String key){
        StringBuilder result = new StringBuilder();
        String msg = message.toUpperCase();
        String k = key.toUpperCase();
        int keyIndex =0;

        for(char c : msg.toCharArray()){
            if (Character.isLetter(c)){
                int shift = k.charAt(keyIndex) - 'A';
                char encryptedChar = (char)(((c - 'A' + shift) % 26) + 'A');
                result.append(encryptedChar);
                keyIndex = (keyIndex +1) % k.length();
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String decrypt(String ciphertext, String key){
        StringBuilder result = new StringBuilder();
        String ct = ciphertext.toUpperCase();
        String k = key.toUpperCase();
        int keyIndex =0;

        for(char c : ct.toCharArray()){
            if (Character.isLetter(c)){
                int shift = k.charAt(keyIndex) - 'A';
                char decryptedChar = (char)(((c - 'A' - shift +26) % 26) + 'A');
                result.append(decryptedChar);
                keyIndex = (keyIndex +1) % k.length();
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }
}
