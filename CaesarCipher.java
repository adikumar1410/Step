
import java.util.Scanner;

public class CaesarCipher {
    
    public static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();
        
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            
            if (ch >= 'A' && ch <= 'Z') { 
                ch = (char) ((ch - 'A' + shift) % 26 + 'A');
            } 
            else if (ch >= 'a' && ch <= 'z') {
                ch = (char) ((ch - 'a' + shift) % 26 + 'a');
            }
            encrypted.append(ch);
        }
        return encrypted.toString();
    }
    
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));  // reverse shift
    }
    
    public static void displayASCII(String label, String text) {
        System.out.println(label + ": " + text);
        System.out.print("ASCII: ");
        for (int i = 0; i < text.length(); i++) {
            System.out.print((int) text.charAt(i) + " ");
        }
        System.out.println("\n");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        System.out.print("Enter shift value: ");
        int shift = sc.nextInt();
        
        String encrypted = encrypt(text, shift);
        
        String decrypted = decrypt(encrypted, shift);
        
        System.out.println("\n--- Caesar Cipher Result ---");
        displayASCII("Original", text);
        displayASCII("Encrypted", encrypted);
        displayASCII("Decrypted", decrypted);
        
        if (text.equals(decrypted)) {
            System.out.println(" Decryption successful! Original text restored.");
        } else {
            System.out.println(" Decryption failed.");
        }
        
        sc.close();
    }
}
