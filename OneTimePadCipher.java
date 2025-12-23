public class OneTimePadCipher implements Cipher {
    @Override
    public String getName(){
        return "One-Time Pad Cipher";
    }
    @Override
    public String encrypt(String message, String key){
        if(key.length() < message.length()){
            return "ERROR: key must be at least as long as the message.";
        }
        StringBuilder result = new StringBuilder();
        String msg = message.toUpperCase();
        String k = key.toUpperCase();

        for(int i=0; i< msg.length(); i++){
            char c = msg.charAt(i);
            if(Character.isLetter(c)){
                int msgVal = c - 'A';
                int keyVal = k.charAt(i) - 'A';
                char encryptedChar = (char)(((msgVal + keyVal) % 26) + 'A');
                result.append(encryptedChar);
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String decrypt(String ciphertext, String key){
        if(key.length() < ciphertext.length()){
            return "ERROR: key must be at least as long as the ciphertext.";
        }
        StringBuilder result = new StringBuilder();
        String ct = ciphertext.toUpperCase();
        String k = key.toUpperCase();

        for(int i=0; i< ct.length(); i++){
            char c = ct.charAt(i);
            if(Character.isLetter(c)){
                int ctval = c - 'A';
                int keyval = k.charAt(i) - 'A';

                char decryptedchar = (char) (((ctval - keyval + 26) % 26) + 'A');
                result.append(decryptedchar);
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }  
}
