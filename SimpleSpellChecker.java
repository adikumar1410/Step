
import java.util.Scanner;

public class SimpleSpellChecker {
    
    
    public static String[] splitSentence(String sentence) {
        sentence = sentence.trim(); 
        int n = sentence.length();
        String[] words = new String[50]; 
        int wordCount = 0;
        int start = 0;
        
        for (int i = 0; i < n; i++) {
            char c = sentence.charAt(i);
            if (c == ' ' || c == '.' || c == ',' || c == '!' || c == '?') {
                if (start < i) {
                    words[wordCount++] = sentence.substring(start, i);
                }
                start = i + 1;
            }
        }
        if (start < n) {
            words[wordCount++] = sentence.substring(start);
        }
        
        
        String[] result = new String[wordCount];
        for (int i = 0; i < wordCount; i++) {
            result[i] = words[i];
        }
        return result;
    }

    
    public static int stringDistance(String w1, String w2) {
        int len1 = w1.length();
        int len2 = w2.length();
        int distance = 0;

        if (len1 == len2) {
            for (int i = 0; i < len1; i++) {
                if (w1.charAt(i) != w2.charAt(i)) {
                    distance++;
                }
            }
        } else {
            distance = Math.abs(len1 - len2);
            int minLen = Math.min(len1, len2);
            for (int i = 0; i < minLen; i++) {
                if (w1.charAt(i) != w2.charAt(i)) {
                    distance++;
                }
            }
        }
        return distance;
    }

    
    public static String findClosestWord(String word, String[] dictionary) {
        int minDistance = Integer.MAX_VALUE;
        String closest = word; 
        for (String dictWord : dictionary) {
            int dist = stringDistance(word.toLowerCase(), dictWord.toLowerCase());
            if (dist < minDistance) {
                minDistance = dist;
                closest = dictWord;
            }
        }
        if (minDistance <= 2) {
            return closest;
        }
        return word; 
    }

    
    public static void spellCheck(String sentence, String[] dictionary) {
        String[] words = splitSentence(sentence);

        System.out.printf("%-15s %-15s %-10s %-15s\n", "Word", "Suggestion", "Distance", "Status");
        System.out.println("");

        for (String word : words) {
            String suggestion = findClosestWord(word, dictionary);
            int distance = stringDistance(word.toLowerCase(), suggestion.toLowerCase());

            if (word.equalsIgnoreCase(suggestion)) {
                System.out.printf("%-15s %-15s %-10d %-15s\n", word, "-", 0, "Correct");
            } else {
                System.out.printf("%-15s %-15s %-10d %-15s\n", word, suggestion, distance, "Misspelled");
            }
        }
    }

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] dictionary = {"this", "is", "a", "simple", "spell", "checker", "program", "java"};

        System.out.println("Enter a sentence: ");
        String sentence = sc.nextLine();

        spellCheck(sentence, dictionary);
        sc.close();
    }
}
