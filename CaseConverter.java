
import java.util.*;

public class CaseConverter {
    
    public static String toUpperManual(String text) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (ch >= 'a' && ch <= 'z') {
                result.append((char)(ch - 32));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    public static String toLowerManual(String text) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                result.append((char)(ch + 32));
            } else {
                result.append(ch);
            }
        }
        return result.toString();
    }
    
    public static String toTitleManual(String text) {
        StringBuilder result = new StringBuilder();
        boolean newWord = true;
        for (char ch : text.toCharArray()) {
            if (Character.isWhitespace(ch)) {
                result.append(ch);
                newWord = true;
            } else {
                if (newWord) {
                    
                    if (ch >= 'a' && ch <= 'z') {
                        result.append((char)(ch - 32));
                    } else {
                        result.append(ch);
                    }
                    newWord = false;
                } else {
                   
                    if (ch >= 'A' && ch <= 'Z') {
                        result.append((char)(ch + 32));
                    } else {
                        result.append(ch);
                    }
                }
            }
        }
        return result.toString();
    }
    
    public static void compareResults(String original) {
        String upperManual = toUpperManual(original);
        String lowerManual = toLowerManual(original);
        String titleManual = toTitleManual(original);
        
        String upperBuiltIn = original.toUpperCase();
        String lowerBuiltIn = original.toLowerCase();
        
        System.out.println("\nConversion Results.");
        System.out.printf("%-15s %-30s %-30s\n", "Type", "Manual", "Built-in");
        System.out.println();
        System.out.printf("%-15s %-30s %-30s\n", "Uppercase", upperManual, upperBuiltIn);
        System.out.printf("%-15s %-30s %-30s\n", "Lowercase", lowerManual, lowerBuiltIn);
        System.out.printf("%-15s %-30s %-30s\n", "Title Case", titleManual, "(No direct method)");
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter text: ");
        String text = sc.nextLine();
        
        compareResults(text);
        
        sc.close();
    }
}
