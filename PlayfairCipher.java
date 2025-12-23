
public class PlayfairCipher implements Cipher{
    private char[][] matrix = new char[5][5];

    @Override
    public String getName(){
        return "Playfair Cipher";
    }
    private void generateMatrix(String key){
        String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        String combined = key.toUpperCase().replace("J", "I")+ alphabet;
        StringBuilder uniqueChars = new StringBuilder();
        for(char c : combined.toCharArray()){
            if(uniqueChars.indexOf(String.valueOf(c)) == -1 && Character.isLetter(c)){
                uniqueChars.append(c);
            }
        }
        int idx = 0;
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                matrix[i][j] = uniqueChars.charAt(idx++);
            }
        }

    }
    private int[] getPos(char c){
        for(int i=0; i<5; i++){
            for(int j=0; j<5; j++){
                if(matrix[i][j] == c) return new int[]{i,j};
            }
        }
        return null;
    }
    private String prepareText(String text, boolean encrypt){
        String t = text.toUpperCase().replace("J", "I").replaceAll("[^A-Z]", "");
        if(!encrypt) return t;

        StringBuilder prepared = new StringBuilder();
        for(int i=0; i<t.length(); i++){
            prepared.append(t.charAt(i));
            if(i + 1 < t.length()){
                if(t.charAt(i) == t.charAt(i+1)){
                    prepared.append('X');
                }else{
                    prepared.append(t.charAt(++i));
                }
            }
        }
        if(prepared.length() % 2 !=0) prepared.append('X');
        return prepared.toString(); 
    }
    @Override
    public String encrypt(String message, String key){
        generateMatrix(key);
        String prepared = prepareText(message, true);
        StringBuilder result = new StringBuilder();

        for(int i = 0; i<prepared.length(); i +=2){
            int[] p1 = getPos(prepared.charAt(i));
            int[] p2 = getPos(prepared.charAt(i + 1));

            if(p1[0] == p2[0]){
                result.append(matrix[p1[0]][p1[1]+1]%5);
                result.append(matrix[p2[0]][p2[1]+1]%5);
            }else if (p1[1] == p2[1]){
                result.append(matrix[(p1[0] + 1)% 5][p1[1]]);
                result.append(matrix[(p2[0]+1)%5][p2[1]]);
            }else{
                result.append(matrix[p1[0]][p2[1]]);
                result.append(matrix[p2[0]][p1[1]]);
            }
        }
        return result.toString();
    }
    @Override
    public String decrypt(String ciphertext, String key){
        generateMatrix(key);
        String prepared = prepareText(ciphertext, false);
        StringBuilder result = new StringBuilder();

        for(int i=0; i<prepared.length(); i+=2){
            int[] p1 = getPos(prepared.charAt(i));
            int[] p2 = getPos(prepared.charAt(i+1));

            if(p1[0] == p2[0]){
                result.append(matrix[p1[0]][(p1[1] +4)%5]);
                result.append(matrix[p2[0]][(p2[1]+4)%5]);
            }else if(p1[1] == p2[1]){
                result.append(matrix[p1[0]][(p1[1] + 4) % 5]);
                result.append(matrix[p2[0]][(p2[1] + 4) % 5]);
            }else{
                result.append(matrix[p1[0]][p2[1]]);
                result.append(matrix[p2[0]][p1[1]]);
            }
        }
        return result.toString();
    }
}
