import java.util.*;

public class CSVAnalyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter CSV data (header first, end with empty line):");
        List<String> lines = new ArrayList<>();
        while (true) {
            String line = sc.nextLine();
            if (line.isEmpty()) break;
            lines.add(line);
        }

        List<List<String>> table = new ArrayList<>();
        for (String row : lines) {
            List<String> fields = new ArrayList<>();
            int i = 0, start = 0;
            while (i <= row.length()) {
                if (i == row.length() || row.charAt(i) == ',') {
                    fields.add(row.substring(start, i).trim());
                    start = i + 1;
                }
                i++;
            }
            table.add(fields);
        }

        System.out.println("\nFormatted Table:");
        for (List<String> fields : table) {
            for (String f : fields) {
                System.out.printf("%-15s", f);
            }
            System.out.println();
        }
    }
}
