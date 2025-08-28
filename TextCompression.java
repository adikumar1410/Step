
import java.util.Scanner;

public class TextCompression {

    public static Object[] countFrequencies(String text) {
        char[] chars = new char[text.length()];
        int[] freq = new int[text.length()];
        int uniqueCount = 0;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            boolean found = false;

            for (int j = 0; j < uniqueCount; j++) {
                if (chars[j] == c) {
                    freq[j]++;
                    found = true;
                    break;
                }
            }
            if (!found) {
                chars[uniqueCount] = c;
                freq[uniqueCount] = 1;
                uniqueCount++;
            }
        }

        char[] uniqueChars = new char[uniqueCount];
        int[] uniqueFreq = new int[uniqueCount];
        for (int i = 0; i < uniqueCount; i++) {
            uniqueChars[i] = chars[i];
            uniqueFreq[i] = freq[i];
        }

        return new Object[]{uniqueChars, uniqueFreq};
    }

    public static String[][] generateCodes(char[] chars, int[] freq) {
        String[][] mapping = new String[chars.length][2];

        for (int i = 0; i < chars.length; i++) {
            mapping[i][0] = String.valueOf(chars[i]);
            mapping[i][1] = Integer.toString(i, 36); 
        }

        return mapping;
    }
    public static String compressText(String text, String[][] mapping) {
        StringBuilder compressed = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            for (String[] map : mapping) {
                if (map[0].charAt(0) == c) {
                    compressed.append(map[1]);
                    break;
                }
            }
        }
        return compressed.toString();
    }

    public static String decompressText(String compressed, String[][] mapping) {
        StringBuilder decompressed = new StringBuilder();

        for (int i = 0; i < compressed.length(); i++) {
            String code = String.valueOf(compressed.charAt(i));

            for (String[] map : mapping) {
                if (map[1].equals(code)) {
                    decompressed.append(map[0]);
                    break;
                }
            }
        }
        return decompressed.toString();
    }

    public static void displayAnalysis(String text, String compressed, String decompressed,
                                       char[] chars, int[] freq, String[][] mapping) {
        System.out.println("\nCharacter Frequency Table:");
        for (int i = 0; i < chars.length; i++) {
            System.out.println("'" + chars[i] + "' -> " + freq[i]);
        }

        System.out.println("\nCompression Mapping:");
        for (String[] map : mapping) {
            System.out.println("'" + map[0] + "' -> " + map[1]);
        }

        System.out.println("\nOriginal Text: " + text);
        System.out.println("Compressed Text: " + compressed);
        System.out.println("Decompressed Text: " + decompressed);

        double efficiency = 100.0 * compressed.length() / text.length();
        System.out.printf("Compression Efficiency: %.2f%%\n", efficiency);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text to compress: ");
        String text = sc.nextLine();

        Object[] result = countFrequencies(text);
        char[] chars = (char[]) result[0];
        int[] freq = (int[]) result[1];

        String[][] mapping = generateCodes(chars, freq);

        String compressed = compressText(text, mapping);

        String decompressed = decompressText(compressed, mapping);

        displayAnalysis(text, compressed, decompressed, chars, freq, mapping);

        sc.close();
    }
}
