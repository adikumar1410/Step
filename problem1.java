
import java.util.*;

public class problem1 {
    
   
    public static List<Integer> findOccurrences(String text, String find) {
        List<Integer> positions = new ArrayList<>();
        int index = text.indexOf(find);
        while (index != -1) {
            positions.add(index);
            index = text.indexOf(find, index + 1);
        }
        return positions;
    }
    
   
    public static String manualReplace(String text, String find, String replace) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            if (i <= text.length() - find.length() && text.substring(i, i + find.length()).equals(find)) {
                result.append(replace); // insert replacement
                i += find.length();     // skip over the original substring
            } else {
                result.append(text.charAt(i));
                i++;
            }
        }
        return result.toString();
    }
    
    public static boolean compareResults(String manual, String text, String find, String replace) {
        String builtin = text.replace(find, replace);
        return manual.equals(builtin);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
            System.out.print("Enter main text: ");
        String text = sc.nextLine();
        
        System.out.print("Enter substring to find: ");
        String find = sc.nextLine();
        
        System.out.print("Enter substring to replace: ");
        String replace = sc.nextLine();
        
        List<Integer> positions = findOccurrences(text, find);
        System.out.println("Occurrences found at positions: " + positions);
       
        String manualResult = manualReplace(text, find, replace);
        System.out.println("Manual Replacement: " + manualResult);
        
        
        String builtinResult = text.replace(find, replace);
        System.out.println("Built-in Replacement: " + builtinResult);
        
        boolean same = compareResults(manualResult, text, find, replace);
        System.out.println("Do both results match? " + same);
        
        sc.close();
    }
}
