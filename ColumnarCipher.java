import java.util.*;
public class ColumnarCipher implements Cipher {
    @Override
    public String getName(){
        return "Columnar Transposition Cipher";
    }
    private int[] getColumnOrder(String key){
        int n = key.length();
        Integer[] indices = new Integer[n];
        for(int i=0; i<n; i++) indices[i] = i;

        Arrays.sort(indices, Comparator.comparingInt(i -> key.charAt(i)));
        int[] order = new int[n];
        for(int i=0; i<n; i++){
            order[i] = indices[i];
        }
        return order;
    }
    @Override
    public String encrypt(String message, String key){
        String msg = message.toUpperCase().replaceAll("[^A-Z]", "");
        String k = key.toUpperCase();
        int numCols = k.length();
        int numRows = (int) Math.ceil((double) msg.length()/numCols);

        char[][] grid = new char[numRows][numCols];
        int charIdx = 0; 

        for(int i= 0; i<numRows; i++){
            for(int j=0; j<numCols; j++){
                if(charIdx < msg.length()){
                    grid[i][j] = msg.charAt(charIdx++);
                }else{
                    grid[i][j] = 'X';
                }
            }
        }
        int[] order = getColumnOrder(k);
        StringBuilder result = new StringBuilder();

        for(int col : order){
            for(int row = 0; row< numRows; row ++){
                result.append(grid[row][col]);
            }
        }
        return result.toString();
    }
    @Override
    public String decrypt(String ciphertext, String key){
        String k = key.toUpperCase();
        int numCols = k.length();   
        int numRows = ciphertext.length()/numCols;

        char[][] grid = new char[numRows][numCols];
        int[] order = getColumnOrder(k);
        int charIdx = 0;

        for(int col : order){
            for(int row = 0; row<numRows; row++){
                if(charIdx < ciphertext.length()){
                    grid[row][col] = ciphertext.charAt(charIdx++);
                }
            }
        }
        StringBuilder result = new StringBuilder();
        for(int i=0; i<numRows; i++){
            for(int j= 0; j< numCols; j++){
            result.append(grid[i][j]);
        }
    }
    return result.toString();
    }
}
