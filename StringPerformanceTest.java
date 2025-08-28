
import java.util.*;

public class StringPerformanceTest {
    
    
    public static long testStringConcat(int n) {
        long start = System.currentTimeMillis();
        String str = "";
        for (int i = 0; i < n; i++) {
            str = str + "abc";  
        }
        long end = System.currentTimeMillis();
        System.out.printf("%-15s %-15d %-15d\n", "String", (end - start), str.length());
        return (end - start);
    }
    
    
    public static long testStringBuilder(int n) {
        long start = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("abc");
        }
        long end = System.currentTimeMillis();
        System.out.printf("%-15s %-15d %-15d\n", "StringBuilder", (end - start), sb.length());
        return (end - start);
    }
    
    
    public static long testStringBuffer(int n) {
        long start = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < n; i++) {
            sbf.append("abc");
        }
        long end = System.currentTimeMillis();
        System.out.printf("%-15s %-15d %-15d\n", "StringBuffer", (end - start), sbf.length());
        return (end - start);
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Enter number of iterations: ");
        int n = sc.nextInt();
        
        System.out.println("\n--- Performance Comparison ---");
        System.out.printf("%-15s %-15s %-15s\n", "Method", "Time(ms)", "Final Length");
        System.out.println(" ");
        
        long stringTime = testStringConcat(n);
        long builderTime = testStringBuilder(n);
        long bufferTime = testStringBuffer(n);
        
        
        System.out.println("\n--- Efficiency Analysis ---");
        if (stringTime > builderTime && stringTime > bufferTime) {
            System.out.println("String is the slowest due to immutability.");
        }
        if (builderTime < bufferTime) {
            System.out.println("StringBuilder is fastest (no synchronization).");
        } else {
            System.out.println("StringBuffer is slower because it is thread-safe (synchronized).");
        }
        
        sc.close();
    }
}
