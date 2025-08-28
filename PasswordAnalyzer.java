
import java.util.*;

public class PasswordAnalyzer {

    public static int[] analyzePassword(String password) {
        int upper = 0, lower = 0, digit = 0, special = 0;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);
            int ascii = (int) ch;

            if (ascii >= 65 && ascii <= 90) {
                upper++;
            } else if (ascii >= 97 && ascii <= 122) { 
                lower++;
            } else if (ascii >= 48 && ascii <= 57) { 
                digit++;
            } else if (ascii >= 33 && ascii <= 126) { 
                special++;
            }
        }

        return new int[]{upper, lower, digit, special};
    }

    public static boolean hasWeakPattern(String password) {
        String[] weakPatterns = {"123", "abc", "qwerty", "password"};
        for (String pattern : weakPatterns) {
            if (password.toLowerCase().contains(pattern)) {
                return true;
            }
        }
        return false;
    }
    public static int calculateScore(String password, int[] counts) {
        int score = 0;
        int length = password.length();

        if (length > 8) {
            score += (length - 8) * 2;
        }

        if (counts[0] > 0) score += 10; 
        if (counts[1] > 0) score += 10; 
        if (counts[2] > 0) score += 10; 
        if (counts[3] > 0) score += 10; 

        if (hasWeakPattern(password)) {
            score -= 10;
        }

        return score;
    }

    public static String strengthLevel(int score) {
        if (score <= 20) return "Weak";
        else if (score <= 50) return "Medium";
        else return "Strong";
    }

    public static String generatePassword(int length) {
        if (length < 4) length = 8; 

        String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        String lower = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        String special = "!@#$%^&*()-_=+[]{};:,.<>?/";

        Random rand = new Random();
        StringBuilder sb = new StringBuilder();

        sb.append(upper.charAt(rand.nextInt(upper.length())));
        sb.append(lower.charAt(rand.nextInt(lower.length())));
        sb.append(digits.charAt(rand.nextInt(digits.length())));
        sb.append(special.charAt(rand.nextInt(special.length())));

        String allChars = upper + lower + digits + special;
        for (int i = 4; i < length; i++) {
            sb.append(allChars.charAt(rand.nextInt(allChars.length())));
        }

        List<Character> chars = new ArrayList<>();
        for (int i = 0; i < sb.length(); i++) {
            chars.add(sb.charAt(i));
        }
        Collections.shuffle(chars);

        StringBuilder shuffled = new StringBuilder();
        for (char c : chars) shuffled.append(c);

        return shuffled.toString();
    }

    public static void displayResults(String[] passwords) {
        System.out.printf("%-15s %-7s %-8s %-10s %-7s %-12s %-8s %-10s\n",
                "Password", "Length", "Upper", "Lower", "Digits", "Specials", "Score", "Strength");
        System.out.println("");

        for (String pwd : passwords) {
            int[] counts = analyzePassword(pwd);
            int score = calculateScore(pwd, counts);
            String strength = strengthLevel(score);

            System.out.printf("%-15s %-7d %-8d %-10d %-7d %-12d %-8d %-10s\n",
                    pwd, pwd.length(), counts[0], counts[1], counts[2], counts[3], score, strength);
        }
    }

    // Main
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take multiple passwords
        System.out.print("Enter number of passwords to analyze: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] passwords = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter password " + (i + 1) + ": ");
            passwords[i] = sc.nextLine();
        }

        System.out.println("\nPassword Analysis Report:");
        displayResults(passwords);

        // Generate new strong password
        System.out.print("\nEnter desired length for new password: ");
        int len = sc.nextInt();
        String newPassword = generatePassword(len);
        System.out.println("Generated Strong Password: " + newPassword);

        sc.close();
    }
}
