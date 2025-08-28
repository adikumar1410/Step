
import java.util.Scanner;

public class EmailAnalyzer {
    static boolean isValid(String email) {
        int at = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dot = email.lastIndexOf('.');
        return at > 0 && at == lastAt && dot > at + 1 && dot < email.length() - 1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] emails = new String[50]; int n = 0;
        System.out.println("Enter emails (end with blank):");
        while (true) {
            String e = sc.nextLine();
            if (e.isEmpty()) break;
            emails[n++] = e;
        }

        int valid = 0, invalid = 0, totalUserLen = 0;
        String commonDomain = ""; int maxCount = 0;
        String[] domains = new String[n]; int[] counts = new int[n];

        System.out.printf("%-25s %-12s %-15s %-12s %-10s %-8s\n",
                "Email", "Username", "Domain", "DomainName", "Extension", "Valid");
        for (int i = 0; i < n; i++) {
            String e = emails[i];
            if (isValid(e)) {
                valid++;
                int at = e.indexOf('@');
                int dot = e.lastIndexOf('.');
                String user = e.substring(0, at);
                String domain = e.substring(at + 1);
                String dname = e.substring(at + 1, dot);
                String ext = e.substring(dot + 1);

                totalUserLen += user.length();

                // Count domain frequency
                boolean found = false;
                for (int j = 0; j < i; j++) {
                    if (domains[j] != null && domains[j].equals(domain)) {
                        counts[j]++; found = true;
                        if (counts[j] > maxCount) { maxCount = counts[j]; commonDomain = domain; }
                    }
                }
                if (!found) { domains[i] = domain; counts[i] = 1; if (1 > maxCount) {maxCount=1; commonDomain=domain;} }

                System.out.printf("%-25s %-12s %-15s %-12s %-10s %-8s\n",
                        e, user, domain, dname, ext, "Yes");
            } else {
                invalid++;
                System.out.printf("%-25s %-12s %-15s %-12s %-10s %-8s\n",
                        e, "-", "-", "-", "-", "No");
            }
        }

        System.out.println("\nSummary:");
        System.out.println("Valid emails: " + valid + ", Invalid emails: " + invalid);
        System.out.println("Most common domain: " + commonDomain);
        if (valid > 0) System.out.println("Average username length: " + (totalUserLen / valid));
    }
}
