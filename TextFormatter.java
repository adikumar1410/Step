
import java.util.Scanner;

public class TextFormatter {
    static String[] getWords(String text) {
        String[] tmp = new String[200];
        int count = 0, start = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                if (i > start) tmp[count++] = text.substring(start, i);
                start = i + 1;
            }
        }
        if (start < text.length()) tmp[count++] = text.substring(start);
        String[] words = new String[count];
        for (int i = 0; i < count; i++) words[i] = tmp[i];
        return words;
    }

    static String justify(String[] words, int start, int end, int width, boolean last) {
        StringBuilder sb = new StringBuilder();
        int len = 0; for (int i = start; i <= end; i++) len += words[i].length();
        int gaps = end - start, spaces = width - len;
        if (gaps == 0 || last) { 
            for (int i = start; i <= end; i++) {
                sb.append(words[i]);
                if (i != end) sb.append(" ");
            }
            while (sb.length() < width) sb.append(" ");
        } else { 
            int each = spaces / gaps, extra = spaces % gaps;
            for (int i = start; i <= end; i++) {
                sb.append(words[i]);
                if (i != end) {
                    for (int s = 0; s < each; s++) sb.append(" ");
                    if (extra-- > 0) sb.append(" ");
                }
            }
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        System.out.print("Enter width: ");
        int width = sc.nextInt();

        String[] words = getWords(text);
        int start = 0, len = 0;
        for (int i = 0; i < words.length; i++) {
            if (len + words[i].length() + (i - start) > width) {
                System.out.println(justify(words, start, i - 1, width, false));
                start = i; len = 0;
            }
            len += words[i].length();
        }
        System.out.println(justify(words, start, words.length - 1, width, true));
    }
}
