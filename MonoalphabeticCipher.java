public class MonoalphabeticCipher implements Cipher{
    private final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

    @Override
    public String getName(){
        return "Monoalphabetic Cipher";
    }

    @Override
    public String encrypt(String message, String key){
        if(key.length() !=26){
            return "ERROR: key must be exactly 26 letters.";
        }
        String mapping = key.toUpperCase();
        StringBuilder result = new StringBuilder();
        String msg = message.toUpperCase();

        for(char c : msg.toCharArray()){
            if(Character.isLetter(c)){
                int index = ALPHABET.indexOf(c);
                result.append(mapping.charAt(index));
            }else{
                result.append(c);
            }
        }
        return result.toString();
    }

    @Override
    public String decrypt(String ciphertext, String key){
        if(key.length() != 26){
            return "ERROR: key must be exactly 26 letters.";
        }

        String mapping = key.toUpperCase();
        StringBuilder result = new StringBuilder();
        String ct = ciphertext.toUpperCase();

        for(char c : ct.toCharArray()){
            if (Character.isLetter(c)){
                int index = mapping.indexOf(c);
                result.append(ALPHABET.charAt(index));
            } else {
                result.append(c);
            }
        }
        return result.toString();
    }
}
