import java.util.Arrays;
public class RailFenceCipher implements Cipher {
    @Override
    public String getName(){
        return "Rail Fence Cipher";
    }
    @Override
    public String encrypt(String message, String key){
        try{
            int rails = Integer.parseInt(key.trim());
            if(rails <= 1) return message;

            String msg = message.toUpperCase().replaceAll("[^A-Z]", "");
            char[][] fence = new char[rails][msg.length()];
            for(char[] row : fence) Arrays.fill(row, '\n');
            int row = 0;
            boolean movingDown = false;

            for(int i=0; i<msg.length(); i++){
                fence[row][i] = msg.charAt(i);
                if(row == 0 || row == rails -1) movingDown = !movingDown;
                row += movingDown ? 1 : -1;

            }
            StringBuilder result = new StringBuilder();
            for(int i=0; i<rails; i++){
                for(int j=0; j<msg.length(); j++){
                    if(fence[i][j] != '\n') result.append(fence[i][j]);
                }
            }
            return result.toString();
        }catch(NumberFormatException e){
            return "ERROR : Rail fence key musit be an integer.";
        }
    }
    @Override 
    public String decrypt(String ciphertext, String key){
        try{
            int rails = Integer.parseInt(key.trim());
            if(rails<= 1) return ciphertext;

            int len = ciphertext.length();
            char[][] fence = new char[rails][len];
            for(char[] r : fence) Arrays.fill(r, '\n');

            int row = 0;
            boolean movingDown = false;
            for(int i=0; i<len; i++){
                fence[row][i] = '*';
                if(row == 0 || row == rails -1) movingDown =!movingDown;
                row += movingDown ? 1 : -1;
            }
            int index =0;
            for(int i=0; i<rails; i++){
                for(int j=0; j<len; j++){
                    if(fence[i][j] == '*' && index <len){
                        fence[i][j] = ciphertext.charAt(index++);
                    }
                }
            }
            StringBuilder result = new StringBuilder();
            row = 0;
            movingDown = false;
            for(int i =0; i<len; i++){
                result.append(fence[row][i]);
                if(row == 0 || row == rails -1) movingDown = !movingDown;
                row += movingDown ? 1 : -1;
            }
            return result.toString();
        }catch(NumberFormatException e){
            return "ERROR : Rail fence key must be an integer.";
        }
    }
}
