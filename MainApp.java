

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class MainApp {
    private static final List<Cipher> availableCiphers = new ArrayList<>();
    static {
        availableCiphers.add(new CaesarCipher());
        availableCiphers.add(new MonoalphabeticCipher());
        availableCiphers.add(new PolyalphabeticCipher());
        availableCiphers.add(new OneTimePadCipher());
        availableCiphers.add(new PlayfairCipher());
        availableCiphers.add(new RailFenceCipher());
        availableCiphers.add(new ColumnarCipher());
        availableCiphers.add(new RSACipher());
    }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println(" CRYPTOGRAPHY UTILITY SYSTEM");

        while (true) {
            System.out.println("\n--- Choose an Option ---");
            System.out.println("1. Encrypt Message");
            System.out.println("2. Decrypt Message");
            System.out.println("3. Exit");
            System.out.print("Enter your choice(1-3): ");

            String choice = scanner.nextLine();
            if (choice.equals("3")){
                System.out.println("Exiting application. Goodbye!");
                break;
            }
            if (!choice.equals("1") && !choice.equals("2")){
                System.out.println("Invalid choice. Please try again.");
                continue;
            }
            Cipher selectedCipher = selectCipher(scanner);
            if (selectedCipher == null){
                continue;
            }
            System.out.print("Enter the key : ");
            String key = scanner.nextLine();
            System.out.print("Enter the text to process: ");
            String text = scanner.nextLine();

            String output;
            if(choice.equals("1")){
                output = selectedCipher.encrypt(text, key);
                System.out.println("\nEncrypted Message(Ciphertext): " + output);
            }else{
                output = selectedCipher.decrypt(text, key);
                System.out.println("\nDecrypted Message(Plaintext) : "+ output);
            }
        }
        scanner.close();
    }
    private static Cipher selectCipher(Scanner scanner){
        System.out.println("\n---Available Ciphers ---");
        for(int i=0; i< availableCiphers.size(); i++){
            System.out.println((i+1)+ "."+ availableCiphers.get(i).getName());

        }
        System.out.print("Select cipher number:");

        try{
            int cipherIndex = Integer.parseInt(scanner.nextLine()) -1;
            if(cipherIndex >=0 && cipherIndex < availableCiphers.size()){
                return availableCiphers.get(cipherIndex);
            }else{
                System.out.println("Invalid cipher selection.");
                return null;
            }
        }catch(NumberFormatException e){
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }
    }
}
